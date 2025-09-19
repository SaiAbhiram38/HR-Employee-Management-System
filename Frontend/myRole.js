document.addEventListener("DOMContentLoaded", function () {
  const empNumber = localStorage.getItem("empNumber");
  const token = localStorage.getItem("authToken");  // ✅ Get token from localStorage

  console.log("empNumber from localStorage:", empNumber);
  console.log("authToken from localStorage:", token);

  if (!token) {
    alert("No token found. Please login again.");
    window.location.href = "login.html";  // Or wherever your login page is
    return;
  }

  const apiUrl = `http://localhost:8081/app/myRole/${empNumber}`;
  console.log("API URL:", apiUrl);

  fetch(apiUrl, {
    method: "GET",
    headers: {
      "Authorization": "Bearer " + token
    }
  })
  .then((res) => {
    if (!res.ok) throw new Error("Failed to fetch data. Status: " + res.status);
    return res.json();
  })
  .then((response) => {
    console.log("API Response:", response);

    const data = response.Data;
    if (!data) {
      document.getElementById("error").textContent = "No data found!";
      return;
    }

    const tableBody = document.getElementById("data-body");
    tableBody.innerHTML = "";

    const row = document.createElement("tr");

    row.innerHTML = `
      <td>${data.empCode}</td>
      <td>${data.empNumber}</td>
      <td>${data.userName}</td>
      <td>${data.email}</td>
      <td>${data.designation}</td>
      <td>${data.role}</td>
      <td>${data.salary}</td>
      <td>${data.doj}</td>
    `;

    tableBody.appendChild(row);
  })
  .catch((err) => {
    console.error("Fetch error:", err);
    document.getElementById("error").textContent = "Error: " + err.message;
  });
});
