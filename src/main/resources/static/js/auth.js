function login() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch("http://localhost:8080/api/auth/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ email, password })
    })
    .then(res => {
        if (!res.ok) throw new Error("Invalid credentials");
        return res.json();
    })
    .then(data => {
        // ✅ SAVE JWT TOKEN
        localStorage.setItem("token", data.token);

        // ✅ ENTER WEBSITE (DASHBOARD)
        window.location.href = "dashboard.html";
    })
    .catch(err => {
        alert("Login failed");
    });
}
