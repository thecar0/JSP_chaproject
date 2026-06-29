<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>HOME page</title>
<link rel="stylesheet" href="/resources/css/index.css">
</head>
<body>
    <div class="home-wrap">
        <h1>CHACHA HOME</h1>

        <c:if test="${ses.id eq null}">
            <div class="menu">
                <a href="/user/loginpage">로그인</a>
                <a href="/user/register">회원가입</a>
            </div>
        </c:if>

        <c:if test="${ses.id ne null}">
            <div class="welcome login-on">
                <h4>welcome</h4>
                <span>${ses.id}</span> 님<br>
                마지막 접속일 : ${ses.lastlogin} 입니다.
            </div>

            <div class="menu">
                <a href="/brd/register">글쓰기</a>
                <a href="/brd/list">전체 리스트</a>
                <a href="/brd/list?pageNo=1&qty=10&my=true">내 리스트</a>
                <a href="/user/modify">회원정보 수정</a>
                <a href="/user/logout" class="logout">로그아웃</a>
            </div>
        </c:if>
    </div>
</body>
</html>