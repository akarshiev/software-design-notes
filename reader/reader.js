document.querySelectorAll('nav a[hreflang]').forEach(link => {
  link.addEventListener('click', () => {
    const headings = [...document.querySelectorAll('main h2[id]')];
    const target = document.getElementById(location.hash.slice(1));
    const nearTop = target && target.getBoundingClientRect().top >= 0
      && target.getBoundingClientRect().top < window.innerHeight / 2;
    const here = nearTop ? target : headings.filter(h => h.getBoundingClientRect().top <= 110).at(-1);
    link.hash = here ? here.id : '';
  });
});
