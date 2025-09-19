// Autofill empCode from query param
document.addEventListener("DOMContentLoaded", function () {
  const urlParams = new URLSearchParams(window.location.search);
  const empCodeFromURL = urlParams.get("empCode");
  if (empCodeFromURL) {
    document.getElementById("empCode").value = empCodeFromURL;
  }
});

const userRole = (localStorage.getItem("userRole") || "").toUpperCase();
const token = localStorage.getItem("authToken"); // ✅ Get token

if (userRole !== "ADMIN") {
  document.body.innerHTML = "<h2 style='text-align:center; color: red;'>Access Denied. Admins Only.</h2>";
} else {
  document.getElementById("assignEmpNumberForm").addEventListener("submit", function(e) {
    e.preventDefault();

    const empCode = document.getElementById("empCode").value;
    const empNumber = document.getElementById("empNumber").value;
    const errorDiv = document.getElementById("error");

    if (!empCode || !empNumber) {
      errorDiv.textContent = "Please fill all fields.";
      errorDiv.classList.remove("hidden");
      return;
    } else {
      errorDiv.classList.add("hidden");
    }

    if (!token) {
      alert("No token found. Please login again.");
      window.location.href = "login.html";
      return;
    }

    const headers = new Headers();
    headers.append("Content-Type", "application/json");
    headers.append("Authorization", "Bearer " + token); // ✅ Add Bearer token

    fetch("http://localhost:8081/app/assignEmpNumber", {
      method: "POST",
      headers: headers,
      body: JSON.stringify({ empCode, empNumber }),
      credentials: "include" 
    })
    .then(res => {
      if (!res.ok) {
        return res.json().then(data => {
          throw new Error(data.message || "Employee not found, failed to assign empNumber");
        });
      }
      return res.json();
    })
    .then(data => {
      alert(data.data || "empNumber assigned successfully!");
      document.getElementById("assignEmpNumberForm").reset();
    })
    .catch(err => {
      alert("Error assigning empNumber: " + err.message);
    });
  });
}
