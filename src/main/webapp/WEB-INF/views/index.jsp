<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Book &amp; Author Manager</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="fragments/header.jsp" />

<div class="container">
    <div class="hero">
        <h1>Book &amp; Author Management</h1>
        <p>A Spring Boot + JPA + JSP application demonstrating CRUD operations<br>
           with a One-to-Many relationship and an inner-join custom query.</p>
        <div class="actions">
            <a class="btn btn-primary" href="${pageContext.request.contextPath}/authors">Manage Authors</a>
            <a class="btn btn-success" href="${pageContext.request.contextPath}/books">Manage Books</a>
        </div>
    </div>

    <div class="card">
        <h2>Operations Available</h2>
        <ul>
            <li><strong>Create</strong> &mdash; Add new authors and books via JSP forms.</li>
            <li><strong>Read</strong> &mdash; List authors with their books, and a books-with-author view that uses an INNER JOIN custom query.</li>
            <li><strong>Update</strong> &mdash; Edit existing authors or books and persist changes.</li>
        </ul>
    </div>
</div>
</body>
</html>
