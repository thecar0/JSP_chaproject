<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>brd_detail page</title>
<link rel="stylesheet" href="/resources/css/b_detail.css">
</head>
<body>
    <div class="detail-wrap">

        <div class="detail-header">
    		<h1 class="detail-title">${board.title}</h1>

    	<div class="detail-header-btns">
        	<a href="/brd/list">
            	<button class="ghost">리스트</button>
        	</a>

        	<c:if test="${ses.id eq board.writer}">
            	<a href="/brd/modify?bno=${board.bno}">
                	<button>수정</button>
            	</a>
            	<form action="/brd/delete" method="post"
                  	onsubmit="return confirm('정말 삭제하시겠습니까?');">
                	<input type="hidden" name="bno" value="${board.bno}">
                	<button class="danger">삭제</button>
            	</form>
        	</c:if>
    	</div>
		</div>
		
        <!-- meta info -->
        <div class="detail-meta">
            <span>번호: ${board.bno}</span>
            <span>작성자: ${board.writer}</span>
            <span>작성일: ${board.regdate}</span>
            <c:if test="${board.moddate ne null}">
                <span>수정일: ${board.moddate}</span>
            </c:if>
        </div>

        <!-- image -->
        <c:if test="${not empty board.imagefile}">
            <div class="detail-image">
                <img src="/_fileUpload/${board.imagefile}">
            </div>
        </c:if>

        <!-- contents -->
        <div class="detail-content">
            ${board.contents}
        </div>

        <hr>

        <!-- comment input -->
        <div class="comment-write">
            <h3>댓글 입력</h3>
            <input type="text" id="cmtWriter" value="${ses.id}" readonly>
            <textarea rows="5" id="cmtText" placeholder="Add Comment..."></textarea>
            <button id="cmtAddBtn">등록</button>
        </div>

        <!-- comment list -->
        <div id="commentLine" class="comment-list"></div>

    </div>

   	<script type="text/javascript">
		const bno = `<c:out value="${board.bno}" />`;
		const sesId = `<c:out value="${ses.id}" />`;
	</script>
		
	<script type="text/javascript" src="/resources/boardDetails_comment.js"></script>
	
	<script type="text/javascript">
		printCommentList(bno);
	</script>
</body>
</html>