
const empNumber = localStorage.getItem("empNumber");
const token = localStorage.getItem("authToken");

if (!token) {
    alert("No token found. Please login again.");
    window.location.href = "login.html";
}

if (empNumber) {
    const img = document.getElementById("profileImg");
    const uploadBtn = document.getElementById("uploadBtn");
    const imageInput = document.getElementById("imageInput");

    // Load profile image
    fetch(`http://localhost:8081/app/getProfileImage/${empNumber}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        },
    })
        .then(response => {
            if (response.ok) return response.blob();
            else throw new Error("Image not found");
        })
        .then(blob => {
            const imageUrl = URL.createObjectURL(blob);
            if (img) {
                img.src = imageUrl;
                img.style.display = "block";
            }
            if (uploadBtn) uploadBtn.style.display = "none";
        })
        .catch(() => {
            if (img) img.style.display = "none";
            if (uploadBtn) uploadBtn.style.display = "block";
        });

    // Load profile info
    fetch(`http://localhost:8081/app/getProfileInfo/${empNumber}`, {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        },
    })
        .then(res => res.json())
        .then(data => {
            const profile = data.data;
            if (profile) {
                document.getElementById("profileUserName").textContent =
                    `${profile.firstName} ${profile.lastName} (${profile.empNumber})`;
                document.getElementById("profileEmail").textContent = profile.email;
                document.getElementById("profileManagerName").textContent = `RM → ${profile.managerName}`;
            }
        })
        .catch(err => console.error("Error fetching profile info:", err));

    // Upload button click triggers file input
    if (uploadBtn && imageInput) {
        uploadBtn.addEventListener("click", () => imageInput.click());

        imageInput.addEventListener("change", () => {
            const file = imageInput.files[0];
            if (file) {
                const formData = new FormData();
                formData.append("empNumber", empNumber);
                formData.append("profileImage", file);

                fetch("http://localhost:8081/app/saveProfileImage", {
                    method: "POST",
                    body: formData,
                    headers: {
                        "Authorization": "Bearer " + token
                        // DO NOT manually set Content-Type with FormData!
                    },
                })
                    .then(response => {
                        if (response.ok) {
                            alert("Image uploaded successfully!");
                            location.reload();
                        } else {
                            return response.json().then(data => {
                                throw new Error(data.message || "Upload failed");
                            });
                        }
                    })
                    .catch(err => {
                        console.error("Upload error:", err);
                        alert("Error Occured. Please Upload image as JPEG or PNG Format : " + err.message);
                    });
            }
        });
    }
}
