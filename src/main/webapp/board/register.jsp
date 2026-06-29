<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>brd_register page</title>
<link rel="stylesheet" href="/resources/css/b_register.css">
</head>
<body>
    <h1>글쓰기</h1>

    <form action="/brd/insert" method="post" enctype="multipart/form-data">
    	<input type="hidden" name="imagefile" value="${board.imagefile }">

            <label>제목</label>
            <input type="text" name="title" placeholder="제목을 입력하세요">

            <label>작성자</label>
            <input type="text" name="writer" value="${ses.id}" readonly>

            <label>내용</label>
            <textarea name="contents" placeholder="내용을 입력하세요"></textarea>
        
        파일첨부 : <input type="file" name="imagefile">

                <button type="submit">등록</button>
                <button type="reset">초기화</button>

                <a href="<%= request.getContextPath() %>/">
                    <button type="button">HOME</button>
                </a>
	</form>
</body>
</html>