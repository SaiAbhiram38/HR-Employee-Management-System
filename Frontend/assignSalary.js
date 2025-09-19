// Autofill empNumber from query param
document.addEventListener("DOMContentLoaded", function () {
  const urlParams = new URLSearchParams(window.location.search);
  const empNumberFromURL = urlParams.get("empNumber");
  if (empNumberFromURL) {
    document.getElementById("empNumber").value = empNumberFromURL;
  }
});

const userRole = (localStorage.getItem("userRole") || "").toUpperCase();
const token = localStorage.getItem("authToken"); // ✅ Get token


if (userRole !== "ADMIN") {
  document.body.innerHTML = "<h2 style='text-align:center; color: red;'>Access Denied. Admins Only.</h2>";
} else {
  document.getElementById("assignSalaryForm").addEventListener("submit", function (e) {
    e.preventDefault();

    const empNumber = document.getElementById("empNumber").value;
    const salary = document.getElementById("salary").value;
    const errorDiv = document.getElementById("error");

    if (!empNumber || !salary) {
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
    headers.append("Authorization", "Bearer " +token);

    fetch("http://localhost:8081/app/assignSalary", {
      method: "POST",
      headers: headers,
      body: JSON.stringify({ empNumber, salary }),
      credentials: "include" // in case cookies/session needed
    })
      .then(res => {
        if (!res.ok) {
          // read error response body and throw error
          return res.json().then(data => {
            throw new Error(data.message || "Employee not found failed to assign salary");
          });
        }
        return res.json();
      })
      .then(data => {
        alert(data.message || "salary assigned successfully!");
        document.getElementById("assignSalaryForm").reset();
      })
      .catch(err => {
        alert("Error assigning salary: " + err.message);
      });
  });
}
