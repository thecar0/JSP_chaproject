document.getElementById('cmtAddBtn').addEventListener('click', () => {
    const writer = document.getElementById('cmtWriter').value;
    const contents = document.getElementById('cmtText').value.trim();

    if (contents === "") {
        alert("댓글을 입력하세요");
        return;
    }

    const cmtData = {
        bno: bno,
        writer: writer,
        contents: contents
    };

    postComment(cmtData).then(result => {
        if (parseInt(result) > 0) {
            document.getElementById('cmtText').value = "";
            printCommentList(bno);
        } else {
            alert("댓글 등록 실패");
        }
    });
});

// 댓글 등록 요청
async function postComment(data) {
    const resp = await fetch("/cmt/post", {
        method: "post",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });
    return await resp.text();
}

// 댓글 목록 조회
async function getCommentList(bno) {
    const resp = await fetch(`/cmt/list?bno=${bno}`);
    return await resp.json();
}

// 댓글 출력
function printCommentList(bno) {
    getCommentList(bno).then(list => {
        const area = document.getElementById("commentLine");

        if (list.length === 0) {
            area.innerHTML = "<div>댓글이 없습니다.</div>";
            return;
        }

        let html = "";
        list.forEach((cmt, idx) => {
            html += `
                <div class="comment-item">
                    <div>${idx + 1}. ${cmt.writer} [${cmt.regdate}]</div>
                    <input type="text" class="cmtText"
                           value="${cmt.contents}" readonly>
                    ${cmt.writer === sesId ? `
                        <button class="edit" data-cno="${cmt.cno}">수정</button>
                        <button class="del" data-cno="${cmt.cno}">삭제</button>
                    ` : ""}
                </div>
                <hr>
            `;
        });

        area.innerHTML = html;
    });
}

// 댓글 수정 / 삭제 (이벤트 위임)
document.getElementById("commentLine").addEventListener("click", e => {

    // 수정
    if (e.target.classList.contains("edit")) {
        const cno = e.target.dataset.cno;
        const input = e.target.previousElementSibling;

        if (input.readOnly) {
            input.readOnly = false;
            input.focus();
            e.target.innerText = "완료";
        } else {
            updateComment({
                cno: cno,
                contents: input.value
            }).then(result => {
                if (parseInt(result) > 0) {
                    printCommentList(bno);
                } else {
                    alert("수정 실패");
                }
            });
        }
    }

    // 삭제
    if (e.target.classList.contains("del")) {
        if (!confirm("댓글을 삭제하시겠습니까?")) return;

        deleteComment(e.target.dataset.cno).then(result => {
            if (parseInt(result) > 0) {
                printCommentList(bno);
            } else {
                alert("삭제 실패");
            }
        });
    }
});

// 댓글 수정 요청
async function updateComment(data) {
    const resp = await fetch("/cmt/modify", {
        method: "post",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });
    return await resp.text();
}

// 댓글 삭제 요청
async function deleteComment(cno) {
    const resp = await fetch("/cmt/delete", {
        method: "post",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ cno })
    });
    return await resp.text();
}