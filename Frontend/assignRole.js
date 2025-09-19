document.addEventListener("DOMContentLoaded", function () {
  // Autofill empNumber from URL param
  const urlParams = new URLSearchParams(window.location.search);
  const empNumberFromURL = urlParams.get("empNumber");
  if (empNumberFromURL) {
    document.getElementById("empNumber").value = empNumberFromURL;
  }

  const userRole = (localStorage.getItem("userRole") || "").toUpperCase();
  const token = localStorage.getItem("authToken");

  if (userRole !== "ADMIN") {
    document.body.innerHTML = "<h2 style='text-align:center; color: red;'>Access Denied. Admins Only.</h2>";
    return;
  }

  document.getElementById("assignRoleForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const empNumber = document.getElementById("empNumber").value;
    const role = document.getElementById("role").value;
    const errorDiv = document.getElementById("error");

    if (!empNumber || !role) {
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

    fetch("http://localhost:8081/app/assignRole", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + token
      },
      body: JSON.stringify({ empNumber, role })
    })
    .then(res => {
      if (!res.ok) {
        return res.json().then(data => {
          throw new Error(data.message || "Failed to assign role");
        });
      }
      return res.json();
    })
    .then(data => {
      alert(data.description || "Role assigned successfully!");
      document.getElementById("assignRoleForm").reset();
    })
    .catch(err => {
      console.error("Error assigning role:", err);
      alert("Error assigning role: " + err.message);
    });
  });
});
