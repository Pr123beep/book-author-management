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
                   method="post" modelAttribute="book">

            <div class="form-group">
                <form:label path="title">Title *</form:label>
                <form:input path="title" placeholder="e.g. The Alchemist"/>
                <form:errors path="title" cssClass="field-error" element="div"/>
            </div>

            <div class="form-group">
                <form:label path="genre">Genre</form:label>
                <form:input path="genre" placeholder="e.g. Fiction"/>
                <form:errors path="genre" cssClass="field-error" element="div"/>
            </div>

            <div class="form-group">
                <form:label path="publishedYear">Published Year</form:label>
                <form:input path="publishedYear" type="number" placeholder="e.g. 1988"/>
                <form:errors path="publishedYear" cssClass="field-error" element="div"/>
            </div>

            <div class="form-group">
                <form:label path="price">Price (INR)</form:label>
                <form:input path="price" type="number" step="0.01" placeholder="e.g. 350.00"/>
                <form:errors path="price" cssClass="field-error" element="div"/>
            </div>

            <div class="form-group">
                <label for="authorId">Author *</label>
                <select id="authorId" name="authorId" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="a" items="${authors}">
                        <option value="${a.id}"
                            <c:if test="${(not empty selectedAuthorId and selectedAuthorId eq a.id) or
                                          (empty selectedAuthorId and not empty book.author and book.author.id eq a.id)}">selected</c:if>>
                            ${a.name} (${a.country})
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Save</button>
                <a class="btn btn-secondary"
                   href="${pageContext.request.contextPath}/books">Cancel</a>
            </div>
        </form:form>
    </div>
</div>
</body>
</html>
