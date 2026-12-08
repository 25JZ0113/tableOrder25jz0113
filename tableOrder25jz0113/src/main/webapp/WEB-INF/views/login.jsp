<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <title>ログイン</title>
</head>
<body>
    <h1>ログイン v2</h1>

    <%-- エラーメッセージ --%>
    <c:if test="${not empty errorMessage}">
        <p class="error">
            <c:out value="${errorMessage}" />
        </p>
    </c:if>

    <form action="${pageContext.request.contextPath}/LoginServlet"
          method="post">
        <div>
            <label for="loginId">ログインID</label>
            <input type="text" id="loginId" name="loginId"
                   required maxlength="50"
                   value="<c:out value='${param.loginId}' />">
        </div>

        <div>
            <label for="password">パスワード</label>
            <input type="password" id="password" name="password"
                   required>
        </div>

        <button type="submit">ログイン</button>
    </form>

    <p>
        <a href="${pageContext.request.contextPath}/RegisterServlet">
            新規ユーザー登録
        </a>
    </p>
</body>
</html>
