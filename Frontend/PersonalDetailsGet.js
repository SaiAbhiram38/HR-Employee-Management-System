document.addEventListener("DOMContentLoaded", function () {
    const empNumber = localStorage.getItem("empNumber");
    const token = localStorage.getItem("authToken");

    fetch(`http://localhost:8081/app/getPersonalInfo/${empNumber}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(res => {
        if (res.status === 200) {
            return res.json();
        } else {
            throw new Error("No details found. Status: " + res.status);
        }
    })
    .then(responseData => {
        console.log("Personal Details Response:", responseData);

        const data = responseData.Data;

        document.getElementById("empNumber").value = data.empNumber || "";
        document.getElementById("displayName").value = data.displayName || "";
        document.getElementById("firstName").value = data.firstName || "";
        document.getElementById("lastName").value = data.lastName || "";
        document.getElementById("city").value = data.city || "";
        document.getElementById("country").value = data.country || "";
        document.getElementById("pincode").value = data.pincode || "";
        document.getElementById("gender").value = data.gender || "";
        document.getElementById("bloodGroup").value = data.bloodGroup || "";
        document.getElementById("experience").value = data.experience || "";
        document.getElementById("fatherName").value = data.fatherName || "";
        document.getElementById("motherName").value = data.motherName || "";
        document.getElementById("contactNumber").value = data.contactNumber || "";
        document.getElementById("email").value = data.email || "";
        document.getElementById("dateOfBirth").value = data.dateOfBirth || "";
        document.getElementById("salary").value = data.salary || "Salary not assigned";
        document.getElementById("managerEmployeeCode").value = data.managerEmpCode || "Manager not assigned";
        document.getElementById("managerEmployeeName").value = data.managerName || "Manager not assigned";
        document.getElementById("skills").value = data.skills || "";

        // Optional: style unassigned fields gray
        if (!data.managerEmpCode) {
            document.getElementById("managerEmployeeCode").style.color = "gray";
        }
        if (!data.managerName) {
            document.getElementById("managerEmployeeName").style.color = "gray";
        }
        if (!data.salary) {
            document.getElementById("salary").style.color = "gray";
        }
    })
    .catch(err => {
        console.error("Error loading details:", err);
        alert("Failed to load personal details: " + err.message);
    });

    const form = document.getElementById("personalDetailsForm");
    const submitBtn = document.getElementById("submitBtn");

    form.addEventListener("input", function () {
        submitBtn.disabled = false;
    });
});
