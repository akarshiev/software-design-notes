"""Build README.md and both Pages readers: python3 tools/build_handbook.py (markdown-it-py)."""
import re
from html import escape
from pathlib import Path
from urllib.parse import urlsplit

from markdown_it import MarkdownIt

ROOT = Path(__file__).resolve().parents[1]
WEB = "https://akarshiev.github.io/software-design-notes/"
GIT = "https://github.com/akarshiev/software-design-notes/blob/main/"
MD = MarkdownIt("commonmark").enable("table")

INTRO = {
    "uz": "27-raqamli kitobni ikki o'quvchi bir vaqtda so'radi. Kimga berishni qaysi obyekt hal qiladi? Shu savol bilan obyekt vazifalaridan boshlaymiz. Keyin SOLID, design pattern va architecture qarorlarini kod, chizma va masalalar bilan tekshiramiz.",
    "en": "Two readers ask for copy 27 at the same time. Which object owns the decision to lend it? Start with responsibilities, then test SOLID principles, design patterns and architecture decisions with Java, diagrams and worked problems.",
}
GROUPS = (
    (1, 4, "Obyekt va model", "Objects and models"),
    (5, 9, "SOLID tamoyillari", "SOLID principles"),
    (10, 16, "Obyekt yaratish va tuzilishi", "Creating and composing objects"),
    (17, 23, "Xulq, hamkorlik va MVC", "Behavior, collaboration and MVC"),
    (24, 27, "Arxitektura qarorlari", "Architecture decisions"),
)
TASKS = ("code-smells", "capstone")
# Keep canonical search terms visible beside the plain-language Uzbek titles.
TERMS = (
    "OOD va CRC", "Abstraction va encapsulation", "Coupling va cohesion", "UML",
    "SRP", "OCP", "LSP", "ISP", "DIP", "Singleton", "Factory Method", "Adapter",
    "Facade", "Composite", "Proxy", "Decorator", "Template Method", "Chain of Responsibility",
    "State", "Command", "Observer", "Strategy va Flyweight", "MVC", "4+1 views",
    "Architectural styles", "ATAM", "Product lines va ADR",
)
COMMANDS = """```sh
javac --release 17 -d .build examples/*.java
java -cp .build DesignExamples
java -cp .build DesignExamplesChecks
java -cp .build EnrollmentLab
```"""


def read_chapter(path):
    """Reuse each existing lesson and resolve its relative links from the handbook root."""
    heading, _, rest = path.read_text().partition("\n")
    lines = [line for line in rest.splitlines()
             if not line.startswith(("[Contents](", "[Mundarija](", "[Sources](", "[Manbalar]("))]
    def resolve(match):
        url = match[1]
        if urlsplit(url).scheme or url.startswith("#"):
            return match[0]
        return "](" + (path.parent / url).resolve().relative_to(ROOT).as_posix() + ")"
    body = re.sub(r'\]\(([^)]+)\)', resolve, "\n".join(lines).strip())
    return heading.removeprefix("# "), body


def chapters(lang):
    base = ROOT / "uz" if lang == "uz" else ROOT
    result = {}
    for path in sorted((base / "notes").glob("*/README.md")):
        heading, body = read_chapter(path)
        if lang == "uz":
            term = TERMS[int(path.parent.name.split("-")[0]) - 1]
            if term not in heading:
                heading += f" ({term})"
        result[path.parent.name] = heading, body
    for slug in TASKS:
        result[slug] = read_chapter(base / "tasks" / (slug + ".md"))
    result["sources"] = read_chapter(base / "SOURCES.md")
    return result


def contents(data, lang):
    items = list(data.items())
    groups = []
    for first, last, uz, en in GROUPS:
        entries = [f"- [{title}](#{key})" for key, (title, _) in items[first - 1:last]]
        groups.append("**" + (uz if lang == "uz" else en) + "**\n\n" + "\n".join(entries))
    groups.append("\n".join(f"- [{data[key][0]}](#{key})" for key in (*TASKS, "sources")))
    return "\n\n".join(groups)


def practice(lang):
    prompt = ("JDK 17 yoki yangiroq versiyada repo papkasidan bajaring. Darslardagi qisqa kod parchalari muayyan qoidani ko'rsatadi. Quyidagi fayllar to'liq ishlaydigan misollar."
              if lang == "uz" else
              "Run these commands from the repository root with JDK 17 or later. The lesson excerpts isolate individual design decisions. These files contain the runnable examples.")
    return (prompt + "\n\n" + COMMANDS + "\n\n" +
            " · ".join(f"[{name}.java](examples/{name}.java)"
                       for name in ("DesignExamples", "DesignExamplesChecks", "EnrollmentLab")))


def for_web(body):
    # Open Java source as readable code, and let readers download editable drawing files.
    html = MD.render(body)
    html = html.replace('href="examples/', f'href="{GIT}examples/')
    html = re.sub(r'href="([^"]+\.excalidraw)"', r'download href="\1"', html)
    return html.replace("<table>", '<div class="scroll"><table>').replace("</table>", "</table></div>")


def build_page(lang, data):
    uz = lang == "uz"
    title = "Dasturiy ta'minot dizayni" if uz else "Software design"
    toc = "Mundarija" if uz else "Contents"
    switches = " ".join(f'<a hreflang="{code}" lang="{code}" href="{file}"'
                        + (' aria-current="page"' if code == lang else '') + f'>{code.upper()}</a>'
                        for code, file in (("uz", "index.html"), ("en", "en.html")))
    blocks = [f"<h1>{title}</h1>", MD.render(INTRO[lang]), f'<h2 id="contents">{toc}</h2>',
              MD.render(contents(data, lang)), for_web(practice(lang))]
    for slug, (heading, body) in data.items():
        body = re.sub(r'^## ', '### ', body, flags=re.M)
        blocks.extend([f'<h2 id="{slug}">{escape(heading)}</h2>', for_web(body)])
    return f"""<!doctype html>
<html lang="{lang}"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>{title}</title><link rel="stylesheet" href="reader/style.css"><script defer src="reader/reader.js"></script></head>
<body><header><nav><strong>{title}</strong><a class="toc-link" href="#contents">{toc}</a>{switches}</nav></header>
<main>{''.join(blocks)}</main></body></html>
"""


def build_readme(uz, en):
    lines = ["# Software design handbook / Dasturiy ta'minot dizayni",
             f"[O'zbekcha o'qish]({WEB}) · [Read in English]({WEB}en.html)",
             "**UZ** " + INTRO["uz"], "**EN** " + INTRO["en"], "## Mundarija / Contents"]
    for key in uz:
        english = re.sub(r"^\d+\. ", "", en[key][0])
        lines.append(f"- [{uz[key][0]} / {english}](#{key})")
    lines += ["## Amaliyot / Run the examples", practice("uz"), "JDK 17+ · Run from the repository root."]
    for key in uz:
        english = re.sub(r"^\d+\. ", "", en[key][0])
        lines.extend([f'<a id="{key}"></a>', "## " + uz[key][0] + " / " + english])
        for name, body in (("O'zbekcha", uz[key][1]), ("English", en[key][1])):
            body = re.sub(r'^## ', '### ', body, flags=re.M)
            lines += [f"<details><summary>{name}</summary>", body, "</details>"]
    lines.append("To rebuild README and both readers after editing the lessons in `notes/`, `uz/notes/` or `tasks/`, install `markdown-it-py` and run `python3 tools/build_handbook.py`.")
    return "\n\n".join(lines) + "\n"


if __name__ == "__main__":
    uz, en = chapters("uz"), chapters("en")
    if list(uz) != list(en):
        raise ValueError("The Uzbek and English chapter IDs must match.")
    (ROOT / "README.md").write_text(build_readme(uz, en))
    for lang, file, data in (("uz", "index.html", uz), ("en", "en.html", en)):
        (ROOT / file).write_text(build_page(lang, data))
