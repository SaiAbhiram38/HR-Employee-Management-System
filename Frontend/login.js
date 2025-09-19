document.getElementById("loginForm").addEventListener("submit", function (e) {
  e.preventDefault();

  const empNumber = e.target.empNumber.value;
  const password = e.target.password.value;

  const formData = {
    empNumber,
    password
  };

  fetch("http://localhost:8081/app/login", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(formData)
  })
    .then(res => {
      if (res.status === 200) {
        return res.json();
      } else {
        throw new Error("Login failed. Please check your credentials.");
      }
    })
    .then(data => {
      console.log("Login response:", data);

      const responseData = data.Data;
      if (responseData) {
        localStorage.setItem("userRole", (responseData.role || "").toUpperCase());
        localStorage.setItem("userName", responseData.userName || "");
        localStorage.setItem("empNumber", empNumber);
        localStorage.setItem("password", password);
        localStorage.setItem("empCode", responseData.empCode); // ✅ Correct key used
        localStorage.setItem("authToken", responseData.token);
        
      } else {
        throw new Error("Invalid response data from server.");
      }

      alert(data.description || "Login successful!");

      if (
        data.status === "success" ||
        (data.description && data.description.toLowerCase().includes("success"))
      ) {
        window.location.href = "welcome.html";
      }
    })
    .catch(err => {
      console.error("Login error:", err);
      alert("Error: " + err.message);
    });
});
