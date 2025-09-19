document.addEventListener("DOMContentLoaded", function () {
  // Bind upload logic to the first section
  bindUploadEvents(document.querySelector(".doc-table"));

  // Add Section Logic
  window.addSection = function () {
    const wrapper = document.getElementById("tableWrapper");
    const originalTable = wrapper.querySelector(".doc-table");
    const newSection = document.createElement("div");

    const newTable = originalTable.cloneNode(true);

    // Clear input fields
    newTable.querySelectorAll("select").forEach(sel => sel.value = "");
    newTable.querySelectorAll("input[type='file']").forEach(file => file.value = "");
    newTable.querySelectorAll(".fileName").forEach(span => (span.textContent = ""));

    // Add remove button
    const removeBtn = document.createElement("button");
    removeBtn.textContent = "❌ Remove";
    removeBtn.className = "submit";
    removeBtn.style.marginTop = "10px";
    removeBtn.onclick = () => newSection.remove();

    newSection.appendChild(newTable);
    newSection.appendChild(removeBtn);
    newSection.style.marginBottom = "20px";

    wrapper.appendChild(newSection);

    // Rebind upload logic
    bindUploadEvents(newTable);
  };
});

function bindUploadEvents(table) {
  const fileInput = table.querySelector(".fileInput");
  const documentTypeSelect = table.querySelector(".documentType");
  const fileNameSpan = table.querySelector(".fileName");
  const label = table.querySelector(".file-label");
  const previewButton = table.querySelector(".preview-button");
  const deleteButton = table.querySelector(".icon-button[title='Delete']");

  const empCode = localStorage.getItem("empCode");
  const displayName = localStorage.getItem("userName");
  const username = localStorage.getItem("empNumber"); // Assuming this is used for auth
  const password = localStorage.getItem("password");
  const token = localStorage.getItem("authToken")

  // Open file picker on label click
  label.addEventListener("click", () => fileInput.click());

  // Upload when a file is selected
  fileInput.addEventListener("change", function () {
    const file = fileInput.files[0];
    const documentType = documentTypeSelect.value;

    if (!file || !documentType || !empCode || !displayName) {
      alert("Missing required fields.");
      return;
    }

    if (!token) {
      alert("No token found. Please login again.");
      window.location.href = "login.html";
      return;
    }

    const requestObj = {
      empCode,
      documentType,
      documentName: file.name,
      displayName
    };

    const formData = new FormData();
    formData.append("file", file);
    formData.append("request", JSON.stringify(requestObj));

    fetch("http://localhost:8081/app/documents/upload", {
      method: "POST",
      body: formData,
      headers: {
        "Authorization": "Bearer " + token
      }
    })
      .then(response => response.json().then(data => {
        if (!response.ok) throw new Error(data.description || "Upload failed.");
        return data;
      }))
      .then(data => {
        alert(data.description || "Upload successful!");
        fileNameSpan.textContent = file.name;
        deleteButton.classList.remove("hidden"); // If delete should be shown after upload
      })
      .catch(error => {
        console.error("Upload error:", error);
        alert("Upload failed: " + error.message);
      });
  });

  // Preview (download) document
  previewButton.addEventListener("click", function () {
    const documentType = documentTypeSelect.value;
    const token = localStorage.getItem("authToken");

    if (!documentType) {
      alert("Please select a document type to preview.");
      return;
    }

    if (!token) {
      alert("No token found. Please login again.");
      window.location.href = "login.html";
      return;
    }

    fetch(`http://localhost:8081/app/documents/download?empCode=${empCode}&documentType=${encodeURIComponent(documentType)}`, {
      method: "GET",
      headers: {
        "Authorization": "Bearer " + token
      }
    })
      .then(response => {
        if (!response.ok) {
          return response.json().then(data => {
            throw new Error(data.description || "Failed to download document.");
          });
        }
        return response.blob();
      })
      .then(blob => {
        const url = URL.createObjectURL(blob);
        window.open(url, "_blank");
      })
      .catch(error => {
        console.error("Download error:", error);
        alert("Download failed: " + error.message);
      });
  });

  // Delete document
  deleteButton.addEventListener("click", function () {
    const documentType = documentTypeSelect.value;

    if (!documentType) {
      alert("Please select a document type to delete.");
      return;
    }

    if (!confirm("Are you sure you want to delete this document?")) return;

    fetch("http://localhost:8081/app/documents/delete", {
      method: "POST",
      headers: {
        "Authorization": "Bearer " + token,
        "Content-Type": "application/x-www-form-urlencoded"
      },
      body: `empCode=${encodeURIComponent(empCode)}&documentType=${encodeURIComponent(documentType)}`
    })
      .then(response => response.json().then(data => {
        if (!response.ok) throw new Error(data.description || "Delete failed.");
        return data;
      }))
      .then(data => {
        alert(data.description || "Document deleted successfully.");
        // Reset UI
        fileNameSpan.textContent = "";
        fileInput.value = "";
        documentTypeSelect.value = "";
        deleteButton.classList.add("hidden");
      })
      .catch(error => {
        console.error("Delete error:", error);
        alert("Delete failed: " + error.message);
      });
  });
}
