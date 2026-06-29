<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user_login page</title>
<link rel="stylesheet" href="/resources/css/u_login.css">
</head>
<body>
    <div class="login-wrap">
        <h1>LOGIN</h1>

        <form action="/user/login" method="post" class="login-form">
            <div>
                <label>ID</label>
                <input type="text" name="id" placeholder="아이디 입력">
            </div>

            <div>
                <label>PASSWORD</label>
                <input type="password" name="pw" placeholder="비밀번호 입력">
            </div>

            <c:if test="${param.login_msg == 'fail'}">
                <p class="login-error">
                    아이디 또는 비밀번호가 올바르지 않습니다.
                </p>
            </c:if>

            <button type="submit">LOGIN</button>
        </form>
    </div>
</body>
</html>