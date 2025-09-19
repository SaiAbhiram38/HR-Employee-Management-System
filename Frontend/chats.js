const senderEmpNumber = localStorage.getItem("empNumber");
        const authToken = localStorage.getItem("authToken");

        let allEmployees = [];
        let recentChats = [];
        let empMap = {};
        let selectedReceiver = null;

        document.addEventListener("DOMContentLoaded", () => {
            fetchAllEmployees();
            fetchRecentChats();
            document.getElementById("searchInput").addEventListener("input", handleSearch);
        });

        function fetchAllEmployees() {
            fetch("http://localhost:8083/app/projects/getAllEmpNumbers", {
                headers: { "Authorization": "Bearer " + authToken },
            })
                .then(res => res.json())
                .then(response => {
                    if (response.status === "success" && Array.isArray(response.data)) {
                        allEmployees = response.data;
                        response.data.forEach(emp => {
                            empMap[emp.empNumber] = emp.empName;
                        });
                    }
                })
                .catch(error => console.error("Error fetching all employees:", error));
        }

        function fetchRecentChats() {
            fetch(`http://localhost:8081/app/recentChats/${senderEmpNumber}`, {
                headers: { "Authorization": "Bearer " + authToken },
            })
                .then(res => res.json())
                .then(response => {
                    if (response.status === "success" && Array.isArray(response.data)) {
                        recentChats = response.data;
                        renderRecentChats();
                    }
                })
                .catch(error => console.error("Error fetching recent chats:", error));
        }

        function renderRecentChats() {
            const userList = document.getElementById("userList");
            userList.innerHTML = "";

            recentChats.forEach(emp => {
                if (emp.empNumber == senderEmpNumber) return;

                const div = document.createElement("div");
                div.className = "user-item";
                div.innerText = `${emp.empName} (${emp.empNumber})`;
                div.onclick = () => selectReceiver(emp.empNumber, emp.empName);
                userList.appendChild(div);
            });
        }

        function handleSearch() {
            const searchVal = document.getElementById("searchInput").value.trim().toLowerCase();
            const userList = document.getElementById("userList");

            if (searchVal === "") {
                renderRecentChats();
                return;
            }

            const filtered = allEmployees.filter(emp =>
                emp.empNumber.toString().includes(searchVal) ||
                emp.empName.toLowerCase().includes(searchVal)
            );

            userList.innerHTML = "";
            filtered.forEach(emp => {
                if (emp.empNumber == senderEmpNumber) return;

                const div = document.createElement("div");
                div.className = "user-item";
                div.innerText = `${emp.empName} (${emp.empNumber})`;
                div.onclick = () => selectReceiver(emp.empNumber, emp.empName);
                userList.appendChild(div);
            });
        }

        function selectReceiver(empNumber, empName) {
            selectedReceiver = empNumber;
            document.getElementById("chatHeader").innerText = `Chat with ${empName}`;
            loadMessages();
        }

        function loadMessages() {
            if (!selectedReceiver) return;

            fetch(`http://localhost:8081/app/getMessages?sender=${senderEmpNumber}&receiver=${selectedReceiver}`, {
                headers: { Authorization: "Bearer " + authToken },
            })
                .then(res => res.json())
                .then(response => {
                    const chatBox = document.getElementById("chatBox");
                    chatBox.innerHTML = "";

                    if (response.status === "success" && Array.isArray(response.data)) {
                        const messagesByDate = {};

                        response.data.forEach(msg => {
                            if (!messagesByDate[msg.date]) {
                                messagesByDate[msg.date] = [];
                            }
                            messagesByDate[msg.date].push(msg);
                        });

                        Object.keys(messagesByDate)
                            .sort()
                            .forEach(dateKey => {
                                const dateSeparator = document.createElement("div");
                                dateSeparator.style.textAlign = "center";
                                dateSeparator.style.margin = "10px 0";
                                dateSeparator.style.fontSize = "12px";
                                dateSeparator.style.color = "#888";
                                dateSeparator.innerText = dateKey;
                                chatBox.appendChild(dateSeparator);

                                messagesByDate[dateKey].forEach(msg => {
                                    const isSender = msg.sender == senderEmpNumber;

                                    const wrapper = document.createElement("div");
                                    wrapper.className = "message-wrapper " + (isSender ? "sent" : "received");

                                    const messageDiv = document.createElement("div");
                                    messageDiv.className = "message " + (isSender ? "sent" : "received");
                                    messageDiv.innerText = msg.message;

                                    const timeDiv = document.createElement("div");
                                    timeDiv.className = "message-time";
                                    timeDiv.innerText = msg.time;

                                    const contentDiv = document.createElement("div");
                                    contentDiv.className = isSender ? "sender-content" : "receiver-content";
                                    contentDiv.appendChild(messageDiv);
                                    contentDiv.appendChild(timeDiv);

                                    if (!isSender) {
                                        const bubble = document.createElement("div");
                                        bubble.className = "name-bubble";
                                        bubble.textContent = msg.senderName
                                            ? msg.senderName.charAt(0).toUpperCase()
                                            : msg.receiverName.charAt(0).toUpperCase();
                                        wrapper.appendChild(bubble);
                                    }

                                    wrapper.appendChild(contentDiv);
                                    chatBox.appendChild(wrapper);
                                });
                            });

                        chatBox.scrollTo({
                            top: chatBox.scrollHeight,
                            behavior: "smooth",
                        });
                    }
                })
                .catch(error => console.error("Error loading messages:", error));
        }

        function sendMessage() {
            const messageText = document.getElementById("messageInput").value.trim();
            if (!selectedReceiver || messageText === "") return;

            const dto = {
                sender: parseInt(senderEmpNumber),
                receiver: parseInt(selectedReceiver),
                message: messageText,
            };

            fetch("http://localhost:8081/app/sendMessage", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    Authorization: "Bearer " + authToken,
                },
                body: JSON.stringify(dto),
            })
                .then(res => res.json())
                .then(response => {
                    if (response.status === "success") {
                        document.getElementById("messageInput").value = "";
                        loadMessages();
                        fetchRecentChats(); // Refresh recent chats
                    }
                });
        }