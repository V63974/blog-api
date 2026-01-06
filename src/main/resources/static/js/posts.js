const API = "http://localhost:8080/api";
const token = localStorage.getItem("token");

if (!token) {
    window.location.href = "index.html";
}

fetch(API + "/posts", {
    headers: {
        "Authorization": "Bearer " + token
    }
})
.then(res => res.json())
.then(data => {
    let html = "";
    data.content.forEach(post => {
        html += `
            <h3>${post.title}</h3>
            <p>${post.content}</p>
            <a href="comments.html?postId=${post.id}">Comments</a>
            <hr>
        `;
    });
    document.getElementById("posts").innerHTML = html;
});

function logout() {
    localStorage.removeItem("token");
    window.location.href = "index.html";
}
