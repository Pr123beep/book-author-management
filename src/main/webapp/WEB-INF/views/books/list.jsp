<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Books</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="../fragments/header.jsp" />

<div class="container">
    <div class="toolbar">
        <h1>Books <small style="font-size:0.85rem;color:#777;">(INNER JOIN with Authors)</small></h1>
        <a class="btn btn-success" href="${pageContext.request.contextPath}/books/new">+ Add Book</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty books}">
            <div class="card empty">No books found. Add the first one!</div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Year</th>
                    <th>Price</th>
                    <th>Author</th>
                    <th>Country</th>
                    <th style="width:120px;">Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="b" items="${books}">
                    <tr>
                        <td>${b.bookId}</td>
                        <td><strong>${b.title}</strong></td>
                        <td>${b.genre}</td>
                        <td>${b.publishedYear}</td>
                        <td>
                            <c:if test="${not empty b.price}">&#8377; ${b.price}</c:if>
                        </td>
                        <td>${b.authorName}</td>
                        <td>${b.authorCountry}</td>
                        <td>
                            <a class="btn btn-warning btn-sm"
                               href="${pageContext.request.contextPath}/books/${b.bookId}/edit">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
