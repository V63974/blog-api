const API = "http://localhost:8080/api";
const token = localStorage.getItem("token");
const params = new URLSearchParams(window.location.search);
const postId = params.get("postId");

fetch(`${API}/comments/post/${postId}`, {
    headers: {"Authorization": "Bearer " + token}
})
.then(res => res.json())
.then(data => {
    let html = "";
    data.content.forEach(c => {
        html += `<p>${c.comment}</p>`;
    });
    document.getElementById("comments").innerHTML = html;
});

function addComment() {
    fetch(API + "/comments", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },
        body: JSON.stringify({
            comment: document.getElementById("comment").value,
            post: { id: postId }
        })
    })
    .then(() => location.reload());
}
