function register() {
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch("/api/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, email, password })
    })
    .then(res => {
        if (!res.ok) throw new Error("Register failed");
        return res.json();
    })
    .then(() => {
        document.getElementById("message").innerText =
            "Registration successful! Please login.";
    })
    .catch(() => {
        document.getElementById("message").innerText =
            "Registration failed!";
    });
}
