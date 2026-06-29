<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>brd_modify page</title>
<link rel="stylesheet" href="/resources/css/b_modify.css">
</head>
<body>
    <h1>게시글 수정</h1>

    <form action="/brd/update" method="post" enctype="multipart/form-data">

            <label>번호</label>
            <input type="text" name="bno" value="${board.bno}" readonly>

            <label>제목</label>
            <input type="text" name="title" value="${board.title}">

            <label>작성자</label>
            <input type="text" name="writer" value="${board.writer}" readonly>

            <label>작성일</label>
            <span>${board.regdate}</span>

            <label>수정일</label>
            <span>${board.moddate}</span>

            <label>내용</label>
            <img alt="" src="/_fileUpload/${board.imagefile }">
            <textarea name="contents">${board.contents}</textarea>
		
		파일첨부 : <input type="file" name="newfile">
		
            <button type="submit">수정</button>
            <a href="/brd/detail?bno=${board.bno}">
                <button type="button">취소</button>
            </a>
    </form>
</body>
</html>