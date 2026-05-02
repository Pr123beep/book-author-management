<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="../fragments/header.jsp" />

<div class="container">
    <div class="toolbar">
        <h1>Authors</h1>
        <a class="btn btn-success" href="${pageContext.request.contextPath}/authors/new">+ Add Author</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty authors}">
            <div class="card empty">No authors found. Add the first one!</div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Country</th>
                    <th>Books</th>
                    <th style="width:140px;">Actions</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="a" items="${authors}">
                    <tr>
                        <td>${a.id}</td>
                        <td><strong>${a.name}</strong></td>
                        <td>${a.email}</td>
                        <td>${a.country}</td>
                        <td>
                            <c:choose>
                                <c:when test="${empty a.books}">
                                    <span style="color:#999;">No books</span>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="b" items="${a.books}">
                                        <span class="badge">${b.title}</span>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>
                            <a class="btn btn-warning btn-sm"
                               href="${pageContext.request.contextPath}/authors/${a.id}/edit">Edit</a>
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
