# Software Design Notes

[Bitta README](../README.md) · [O'zbekcha sayt](https://akarshiev.github.io/software-design-notes/) · [English site](https://akarshiev.github.io/software-design-notes/en.html)

O'zbekcha OOD, SOLID, design patterns va software architecture konspektlari. Qisqa bullet notes -> Java misol -> mustaqil task -> tahlil.

## Boshlash

- Dastlab klass, interfeys, exception va kolleksiyalarni biling.
- Mavzularni quyidagi tartibda o'qing. Har taskni o'zingiz tanlagan tilda bajaring.
- Java misollar uchun JDK 17+. Repository ildizidan ishga tushiring: `java examples/DesignExamples.java`.
- Yechimli masalalar uchun 1, 9, 19, 26 va 27-darslarni ko'ring.

Har bir dars avval muammoni misolda ko'rsatadi. Keyin chizma va Java parchasidan foydalanib, bajariladigan ishni qadamlar bilan tushuntiradi. Oxiridagi mashqni o'zingiz tanlagan tilda bajaring va berilgan natijalarni tekshiring.

## Mundarija va progress

- [ ] [01. Obyekt va uning vazifasi](notes/01-ood/README.md)
- [ ] [02. Kerakli amallarni ko'rsatish va ichki holatni himoyalash](notes/02-encapsulation/README.md)
- [ ] [03. Modul vazifalari va modullar orasidagi bog'liqlik](notes/03-coupling/README.md)
- [ ] [04. UML orqali bron jarayonini tasvirlash](notes/04-uml/README.md)
- [ ] [05. Bitta aniq vazifa tamoyili](notes/05-srp/README.md)
- [ ] [06. Yangi qoidani kengaytma sifatida qo'shish](notes/06-ocp/README.md)
- [ ] [07. Bir tur o'rnida boshqa turni ishlatish](notes/07-lsp/README.md)
- [ ] [08. Interfeysni mijozga kerakli amallar bo'yicha ajratish](notes/08-isp/README.md)
- [ ] [09. Biznes qoidalarini texnik vositadan ajratish](notes/09-dip/README.md)
- [ ] [10. Bitta nusxadan foydalanish](notes/10-singleton/README.md)
- [ ] [11. Obyekt yaratish tanlovini vorisga berish](notes/11-factory-method/README.md)
- [ ] [12. Eski interfeysni yangi dasturga moslash](notes/12-adapter/README.md)
- [ ] [13. Bir nechta xizmat uchun bitta kirish amali](notes/13-facade/README.md)
- [ ] [14. Bitta element va guruh bilan bir xil ishlash](notes/14-composite/README.md)
- [ ] [15. Obyektga murojaatni vositachi orqali boshqarish](notes/15-proxy/README.md)
- [ ] [16. Obyektni o'rab, amalini kengaytirish](notes/16-decorator/README.md)
- [ ] [17. Umumiy ish tartibini asosiy klassda saqlash](notes/17-template-method/README.md)
- [ ] [18. So'rovni navbatdagi mutaxassisga uzatish](notes/18-chain/README.md)
- [ ] [19. Holatga qarab amal bajarish](notes/19-state/README.md)
- [ ] [20. Amalni saqlash va orqaga qaytarish](notes/20-command/README.md)
- [ ] [21. O'zgarish haqida obunachilarga xabar berish](notes/21-observer/README.md)
- [ ] [22. Algoritm tanlash va umumiy ma'lumotni bo'lishish](notes/22-strategy/README.md)
- [ ] [23. Ma'lumot, ko'rinish va boshqaruvni ajratish](notes/23-mvc/README.md)
- [ ] [24. Tizimga to'rt tomondan qarash va ularni ssenariyda bog'lash](notes/24-views/README.md)
- [ ] [25. Muammoga mos arxitektura uslubini tanlash](notes/25-styles/README.md)
- [ ] [26. Tizim sifatini o'lchash va qarorlarni solishtirish](notes/26-quality/README.md)
- [ ] [27. Bir oiladagi mahsulotlar va arxitektura qarorlari](notes/27-product-lines/README.md)

- [Code smells laboratoriyasi](tasks/code-smells.md)
- [Yakuniy loyiha](tasks/capstone.md)
- [Manbalar va qamrov](SOURCES.md)


## Tekshirish

JDK 17+ bilan repository ildizidan bajaring:

- `javac --release 17 -d .build examples/*.java`
- `java -cp .build DesignExamples`
- `java -cp .build DesignExamplesChecks`
