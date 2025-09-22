// ✅ Firebase Config - Replace with your own config from Firebase Console
const firebaseConfig = {
  apiKey: "AIzaSyC5dJvmRHuK1QfwyqungHsWT3B702TAqtc",
  authDomain: "panel-login-mods.firebaseapp.com",
  projectId: "panel-login-mods",
  storageBucket: "panel-login-mods.firebasestorage.app",
  messagingSenderId: "906793367656",
  appId: "1:906793367656:web:37e0bdd5b0cfac2beaa3dd",
  measurementId: "G-G4D2JYRT5H"
};

// ✅ Initialize Firebase
firebase.initializeApp(firebaseConfig);
const db = firebase.database();

// ✅ Register a New User
function registerUser() {
  const username = document.getElementById("username").value.trim();
  const password = document.getElementById("password").value.trim();
  const expirationDate = document.getElementById("expiry").value;

  if (!username || !password || !expirationDate) {
    alert("Please fill all fields.");
    return;
  }

  const uid = generateUID();
  const now = new Date().toISOString();

  const newUser = {
    uid: uid,
    username: username,
    password: password,
    registrationDate: now,
    expirationDate: expirationDate,
    status: "Active"
  };

  db.ref("users/" + uid).set(newUser, (error) => {
    if (error) {
      alert("Error: " + error.message);
    } else {
      alert("User registered!");
      document.getElementById("username").value = "";
      document.getElementById("password").value = "";
      document.getElementById("expiry").value = "";
    }
  });
}

// ✅ Generate a Random UID (e.g. 'abc123')
function generateUID() {
  return Math.random().toString(36).substr(2, 9);
}

// ✅ Format date to readable string
function formatDate(dateStr) {
  const date = new Date(dateStr);
  return date.toLocaleDateString("en-US", {
    year: 'numeric',
    month: 'short',
    day: 'numeric'
  });
}

// ✅ Load Users and Update Status Automatically
function loadUsers() {
  const tbody = document.getElementById("userTableBody");
  tbody.innerHTML = "";

  db.ref("users").on("value", snapshot => {
    tbody.innerHTML = "";

    let allUsers = {}; // for JSON file

    snapshot.forEach(child => {
      const user = child.val();
      const tr = document.createElement("tr");

      const now = new Date();
      const expDate = new Date(user.expirationDate);
      const timeDiff = expDate - now;
      const daysLeft = Math.ceil(timeDiff / (1000 * 60 * 60 * 24));
      const isExpired = now > expDate;
      const newStatus = isExpired ? "Expired" : "Active";

      // ✅ Auto-remove if expired
      if (isExpired) {
        db.ref("users/" + user.uid).remove();
        return;
      }

      // ✅ Update status if changed
      if (user.status !== newStatus) {
        db.ref("users/" + user.uid).update({ status: newStatus });
      }

      const statusText = `${newStatus} (${daysLeft} day${daysLeft !== 1 ? "s" : ""} left)`;

      tr.innerHTML = `
        <td>${user.username}</td>
        <td>${user.password}</td>
        <td>${user.uid}</td>
        <td>${formatDate(user.registrationDate)}</td>
        <td>${formatDate(user.expirationDate)}</td>
        <td style="color: ${newStatus === 'Expired' ? 'red' : 'green'}; font-weight: bold;">${statusText}</td>
        <td><button class="remove-btn" onclick="removeUser('${user.uid}')">Remove</button></td>
      `;

      tbody.appendChild(tr);

      // ✅ Collect users for JSON export
      allUsers[user.uid] = user;
    });

    // ✅ Save JSON file in realtime
    db.ref("users_json").set(allUsers);
  });
}

// ✅ Remove a User by UID
function removeUser(uid) {
  if (confirm("Are you sure you want to delete this user?")) {
    db.ref("users/" + uid).remove()
      .then(() => alert("User removed!"))
      .catch(error => alert("Error: " + error.message));
  }
}

// ✅ Auto-load on page open
window.onload = function () {
  loadUsers();
};
