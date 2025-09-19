
document.addEventListener("DOMContentLoaded", function () {
    const loggedInEmpCode = localStorage.getItem("empCode");
    const token = localStorage.getItem("authToken");

    if (!token) {
        alert("No token found. Please login again.");
        window.location.href = "login.html";
        return;
    }

    // Set the empCode input if it exists
    const empCodeInput = document.getElementById("empCode");
    if (empCodeInput && loggedInEmpCode) {
        empCodeInput.value = loggedInEmpCode;
    }

    const form = document.getElementById("personalDetailsForm");
    if (!form) return;

    form.addEventListener("submit", function (e) {
        e.preventDefault();

        const formData = {
            empCode: form.empCode.value,
            empNumber: form.empNumber.value,
            displayName: form.displayName.value,
            firstName: form.firstName.value,
            lastName: form.lastName.value,
            skills: form.skills.value,
            city: form.city.value,
            country: form.country.value,
            pincode: form.pincode.value,
            gender: form.gender.value,
            bloodGroup: form.bloodGroup.value,
            experience: form.experience.value,
            fatherName: form.fatherName.value,
            motherName: form.motherName.value,
            contactNumber: form.contactNumber.value,
            email: form.email.value,
            dateOfBirth: form.dateOfBirth.value
        };

        fetch("http://localhost:8081/app/savePersonalInfo", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + token
            },
            body: JSON.stringify(formData)
        })
            .then(res => {
                if (!res.ok) {
                    return res.json().then(err => { throw new Error(err.description || "Failed to save info."); });
                }
                return res.json();
            })
            .then(data => {
                console.log("Response from server:", data);
                alert(data.description || "Personal information saved successfully.");

                if (data.status === "success") {
                    window.location.href = "details.html";
                }
            })
            .catch(err => {
                console.error("Error:", err);
                alert("Something went wrong: " + err.message);
            });
    });
});
