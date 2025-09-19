document.addEventListener("DOMContentLoaded", function () {
  const form = document.getElementById("registerForm");

  form.addEventListener("submit", function (e) {
    e.preventDefault();

    const formData = {
      empCode: form.empCode.value,
      userName: form.userName.value,
      email: form.email.value,
      designation: form.designation.value,
      salaryExpected: form.salaryExpected.value,
      password: form.password.value
    };

    fetch("http://localhost:8081/app/register", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify(formData)
    })
      .then(res => res.json())
      .then(data => {
        console.log("Response from server:", data);

        if (data.status === "success" || (data.message && data.message.toLowerCase().includes("success"))) {
          alert(data.description || "Registration successful!");
          form.reset(); // clear the form
          window.location.href = "UserLogin.html";
        } else {
          alert(data.description || "Registration failed.");
        }
      })
      .catch(err => {
        console.error("Error:", err);
        alert("Error in registration.");
      });
  });
});