document.addEventListener("DOMContentLoaded", function () {
  const urlParams = new URLSearchParams(window.location.search);
  const empNumberFromURL = urlParams.get("empNumber");
  if (empNumberFromURL) {
    document.getElementById("empNumber").value = empNumberFromURL;
  }

  const form = document.getElementById("assignManagerForm");
  const token = localStorage.getItem("authToken"); // ✅ Get token

  form.addEventListener("submit", function (e) {
    e.preventDefault();

    const userEmpNumber = document.getElementById("empNumber").value;
    const managerEmpNumber = document.getElementById("managerEmpNumber").value;
    const assignedBy = localStorage.getItem("empNumber");
    const errorDiv = document.getElementById("error");

    if (!userEmpNumber || !managerEmpNumber) {
      errorDiv.textContent = "Please fill in both fields.";
      errorDiv.classList.remove("hidden");
      return;
    }

    if (!token) {
      alert("No token found. Please login again.");
      window.location.href = "login.html";
      return;
    }

    errorDiv.classList.add("hidden");

    fetch(`http://localhost:8082/app/org/assignManager/${userEmpNumber}/${managerEmpNumber}/${assignedBy}`, {
      method: "POST",
      headers: {
        "Authorization": "Bearer " + token
      }
    })
    .then(res => {
      if (!res.ok) {
        return res.json().then(err => Promise.reject(err));
      }
      return res.json();
    })
    .then(data => {
      alert(data.message || "Manager assigned successfully!");
      form.reset();
    })
    .catch(err => {
      console.error("Error assigning manager:", err);
      alert("Error assigning manager: " + (err.message || "Error to assign Manager"));
    });
  });
});

