document.getElementById("loginForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    try {
        const response = await fetch("http://localhost:8080/api/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        });

        const data = await response.text(); // ✅ FIX

        document.getElementById("msg").innerText = data;

    } catch (err) {
        document.getElementById("msg").innerText = "Server error!";
        console.error(err);
    }
});
