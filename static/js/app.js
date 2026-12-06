document.addEventListener("DOMContentLoaded", () => {
  const root = document.documentElement;
  let t = 0;
  setInterval(() => {
    t += 1;
    root.style.setProperty("--accent", t % 2 === 0 ? "#7c5cff" : "#00d4ff");
  }, 4000);
});
