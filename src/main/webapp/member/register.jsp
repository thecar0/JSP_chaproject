<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user_register page</title>
<link rel="stylesheet" href="/resources/css/u_register.css">
</head>
<body>
    <div class="register-wrap">
        <h1>SIGN UP</h1>
        <h4>✨환영합니다✨</h4>

        <form action="/user/insert" method="post" class="register-form">

            <div>
                <label>ID</label>
                <div class="id-check">
                    <input type="text" name="id" placeholder="아이디 입력">
                    <button type="button" id="idCheckBtn">중복확인</button>
                </div>
            </div>

            <div>
                <label>PASSWORD</label>
                <input type="password" name="pw" placeholder="비밀번호 입력">
            </div>

            <div>
                <label>EMAIL</label>
                <input type="text" name="email" placeholder="test@test.com">
            </div>

            <div>
                <label>PHONE</label>
                <input type="text" name="phone" placeholder="000-0000-0000">
            </div>

            <button type="submit">회원가입</button>
        </form>

        <a href="/" class="home-link">← HOME</a>
    </div>

<script>
document.getElementById("idCheckBtn").addEventListener("click", () => {
    const id = document.querySelector("input[name='id']").value;

    if (!id) {
        alert("아이디 입력해주세요");
        return;
    }

    isCheckToServer(id).then(result => {
        if (result === "OK") {
            alert("사용 가능한 아이디입니다.");
        } else {
            alert("이미 사용중인 아이디입니다.");
        }
    });
});

async function isCheckToServer(id) {
    const resp = await fetch(`/user/idCheck?id=` + id);
    return await resp.text();
}
</script>
</body>
</html>