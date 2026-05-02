<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="../fragments/header.jsp" />

<div class="container">
    <div class="card">
        <h1 style="color:#c62828;">${empty errorTitle ? "Something went wrong" : errorTitle}</h1>
        <p>${errorMessage}</p>
        <a class="btn btn-primary" href="${pageContext.request.contextPath}/">Back to Home</a>
    </div>
</div>
</body>
</html>
