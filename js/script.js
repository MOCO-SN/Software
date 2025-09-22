const body = document.querySelector("body"),
      nav = document.querySelector("nav"),
      modeToggle = document.querySelector(".dark-light"),
      searchToggle = document.querySelector(".searchToggle"),
      sidebarOpen = document.querySelector(".sidebarOpen"),
      siderbarClose = document.querySelector(".siderbarClose");

      let getMode = localStorage.getItem("mode");
          if(getMode && getMode === "dark-mode"){
            body.classList.add("dark");
          }

// js code to toggle dark and light mode
      modeToggle.addEventListener("click" , () =>{
        modeToggle.classList.toggle("active");
        body.classList.toggle("dark");

        // js code to keep user selected mode even page refresh or file reopen
        if(!body.classList.contains("dark")){
            localStorage.setItem("mode" , "light-mode");
        }else{
            localStorage.setItem("mode" , "dark-mode");
        }
      });

// js code to toggle search box
        searchToggle.addEventListener("click" , () =>{
        searchToggle.classList.toggle("active");
      });
 
      
//   js code to toggle sidebar
sidebarOpen.addEventListener("click" , () =>{
    nav.classList.add("active");
});

body.addEventListener("click" , e =>{
    let clickedElm = e.target;

    if(!clickedElm.classList.contains("sidebarOpen") && !clickedElm.classList.contains("menu")){
        nav.classList.remove("active");
    }
});


//search

const searchInput = document.getElementById('searchInput');
const appList = document.getElementById('appList');

// Add event listener for input
searchInput.addEventListener('keyup', () => {
  const filter = searchInput.value.toLowerCase();
  const apps = appList.getElementsByTagName('li');

  // Loop through all list items and show/hide based on the filter
  Array.from(apps).forEach(app => {
    const text = app.textContent.toLowerCase();
    if (text.includes(filter)) {
      app.style.display = '';
    } else {
      app.style.display = 'none';
    }
  });
});

document.addEventListener("DOMContentLoaded", function() {
  var overlay = document.getElementById("overlay");
  var okBtn = document.getElementById("okBtn");
  var updateBtn = document.getElementById("updateBtn");

  // Function to handle OK button click
  okBtn.addEventListener("click", function() {
      overlay.style.display = "none";


      // window.location.href = "index.html";
  });

  // Function to handle Update button click
  updateBtn.addEventListener("click", function() {
      // Redirect user to the update URL
      window.location.href = "https://www.instagram.com/_sachin_2006_01/";
  });

  // Show the overlay on startup
  overlay.style.display = "block";
  
});

// function getDeviceInfo() {
//   const deviceInfo = `
//     Screen Resolution: ${window.screen.width} x ${window.screen.height}
//     Viewport Size: ${window.innerWidth} x ${window.innerHeight}
//     User Agent: ${navigator.userAgent}
//     Platform: ${navigator.platform}
//     Language: ${navigator.language}
//     Online Status: ${navigator.onLine ? "Yes" : "No"}
//   `;
//   return deviceInfo;
// }

// // Function to display the device information in an alert on page load
// window.onload = function () {
//   const info = getDeviceInfo();
//   alert("Device Information:\n" + info);
// };
