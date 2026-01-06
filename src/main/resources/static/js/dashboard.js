const token = localStorage.getItem("token");

fetch("/api/posts?page=0&size=10", {
    headers: {
        Authorization: "Bearer " + token
    }
})
.then(res => res.json())
.then(data => {
    const postsDiv = document.getElementById("posts");
    data.content.forEach(p => {
        postsDiv.innerHTML += `
            <div class="post-card">
                <h3>${p.title}</h3>
                <p>${p.content}</p>
            </div>
        `;
    });
});

function logout() {
    localStorage.removeItem("token");
    window.location.href = "index.html";
}
