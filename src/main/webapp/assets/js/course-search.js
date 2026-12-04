// Filters course cards by course title, description, or instructor.
document.addEventListener("DOMContentLoaded", () => {
  const search = document.getElementById("courseSearch");
  const grid = document.getElementById("courseGrid");
  const empty = document.getElementById("noCourses");
  if (!search || !grid || !empty) return;
  search.addEventListener("input", () => {
    const term = search.value.trim().toLowerCase();
    let count = 0;
    grid.querySelectorAll("article").forEach(card => {
      const matches = card.textContent.toLowerCase().includes(term);
      card.hidden = !matches;
      if (matches) count++;
    });
    empty.hidden = count !== 0;
  });
});
