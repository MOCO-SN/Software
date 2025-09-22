// script.js

document.getElementById('searchInput').addEventListener('input', function () {
    const searchValue = this.value.toLowerCase();
    const items = document.querySelectorAll('.item');
  
    items.forEach(item => {
      const itemText = item.textContent.toLowerCase();
      if (itemText.includes(searchValue)) {
        item.classList.remove('hidden');
      } else {
        item.classList.add('hidden');
      }
    });
  });
  