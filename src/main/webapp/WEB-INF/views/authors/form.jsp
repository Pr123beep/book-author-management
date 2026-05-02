<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${pageTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<jsp:include page="../fragments/header.jsp" />

<div class="container">
    <h1>${pageTitle}</h1>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="card">
        <form:form action="${pageContext.request.contextPath}${formAction}"
                   method="post" modelAttribute="author">

            <div class="form-group">
                <form:label path="name">Name *</form:label>
                <form:input path="name" placeholder="e.g. J.K. Rowling" />
                <form:errors path="name" cssClass="field-error" element="div"/>
            </div>

            <div class="form-group">
                <form:label path="email">Email *</form:label>
                <form:input path="email" type="email" placeholder="author@example.com" />
                <form:errors path="email" cssClass="field-error" element="div"/>
            </div>

            <div class="form-group">
                <form:label path="country">Country</form:label>
                <form:input path="country" placeholder="e.g. United Kingdom" />
                <form:errors path="country" cssClass="field-error" element="div"/>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Save</button>
                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/authors">Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>
