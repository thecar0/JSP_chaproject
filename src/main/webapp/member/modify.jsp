<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user_modify page</title>
<link rel="stylesheet" href="/resources/css/u_modify.css">
</head>
<body>

<div class="modify-wrap">
    <h1>회원정보 수정</h1>

    <c:if test="${param.delete_msg == 'fail'}">
        <p class="msg error">회원 탈퇴에 실패했습니다. 다시 시도해주세요.</p>
    </c:if>
    <c:if test="${param.delete_msg == 'ok'}">
        <p class="msg success">회원 탈퇴 완료</p>
    </c:if>

    <form action="/user/updateUser" method="post" class="modify-form">

        <div class="form-group">
            <label>ID</label>
            <input type="text" name="id" value="${ses.id}" readonly>
        </div>

        <div class="form-group">
            <label>PASSWORD</label>
            <input type="password" name="pw" placeholder="pw...">
        </div>

        <div class="form-group">
            <label>EMAIL</label>
            <input type="text" name="email" value="${ses.email}">
        </div>

        <div class="form-group">
            <label>PHONE</label>
            <input type="text" name="phone" value="${ses.phone}">
        </div>

        <div class="info">
            <span>최종 로그인 : ${ses.lastlogin}</span>
            <span>등록일 : ${ses.regdate}</span>
        </div>

        <button type="submit" class="btn primary">수정</button>
        <button type="button" class="btn danger"
                onclick="location.href='/user/deleteUser'">
            회원 탈퇴
        </button>
    </form>

    <a href="/" class="home-link">← HOME</a>
</div>

</body>
</html>