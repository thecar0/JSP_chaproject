<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>brd_list page</title>
<link rel="stylesheet" href="/resources/css/b_list.css">
</head>
<body>

<div class="board-wrap">

    <div class="board-header">
        <h1>전체 게시글 <span>(${ph.totalCount})</span></h1>
        <a href="/brd/register" class="write-btn">글쓰기</a>
    </div>

    <!-- search -->
    <form action="/brd/list" method="get" class="search-form">
        <select name="type">
            <option>Choose...</option>
            <option value="t">Title</option>
            <option value="w">Writer</option>
            <option value="c">Contents</option>
            <option value="twc">ALL</option>
        </select>

        <input type="text" name="keyword" placeholder="keyword...">

        <input type="hidden" name="pageNo" value="1">
        <input type="hidden" name="qty" value="10">
        <button type="submit">검색</button>
    </form>

    <!-- list -->
    <div class="board-list">
        <c:forEach items="${list}" var="board">
            <a href="/brd/detail?bno=${board.bno}" class="board-item">

                <div class="thumb">
                    <img src="/_fileUpload/th_${board.imagefile}" alt="">
                </div>
                
                <div class="content">
                    <h3>${board.title}</h3>
                    <div class="meta">
                        <span>No. ${board.bno}</span>
                        <span>${board.writer}</span>
                        <span>${board.regdate}</span>
                    </div>
                </div>
            </a>
        </c:forEach>
    </div>

    <!-- pagination -->
    <div class="pagination">
        <c:if test="${ph.prev}">
            <a href="/brd/list?pageNo=${ph.startPage-1}&qty=10&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}">
                ‹
            </a>
        </c:if>

        <c:forEach begin="${ph.startPage}" end="${ph.endPage}" var="i">
            <a href="/brd/list?pageNo=${i}&qty=10&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}">
                ${i}
            </a>
        </c:forEach>

        <c:if test="${ph.next}">
            <a href="/brd/list?pageNo=${ph.endPage+1}&qty=10&type=${ph.pagingVO.type}&keyword=${ph.pagingVO.keyword}">
                ›
            </a>
        </c:if>
    </div>

    <a href="/" class="home-link">← HOME</a>
</div>

</body>
</html>