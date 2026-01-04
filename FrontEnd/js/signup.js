document.getElementById("signupForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    try {
        const response = await fetch("http://localhost:8080/api/signup", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        });

        const data = await response.json();

        if(response.ok){
            document.getElementById("msg").innerText = "Signup successful!";
            document.getElementById("signupForm").reset();
        } else {
            document.getElementById("msg").innerText = data.message || "Signup failed";
        }
    } catch (err) {
        document.getElementById("msg").innerText = "Server error!";
        console.error(err);
    }
});
