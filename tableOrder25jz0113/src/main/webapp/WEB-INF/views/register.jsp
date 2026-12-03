<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <title>ユーザー登録</title>
</head>
<body>

    <h1>ユーザー登録</h1>
    <%-- ユーザー登録フォーム --%>
    <form action="${pageContext.request.contextPath}/RegisterServlet"
          method="post">
        <div>
            <label for="loginId">ログインID</label>
            <input type="text" id="loginId" name="loginId"
                   required maxlength="50">
        </div>

        <div>
            <label for="name">名前</label>
            <input type="text" id="name" name="name"
                    maxlength="50">
        </div>

        <div>
            <label for="password">パスワード</label>
            <input type="password" id="password" name="password">
        </div>

        <div>
            <label for="passwordConfirm">パスワード（確認）</label>
            <input type="password" id="passwordConfirm"
                   name="passwordConfirm" required>
        </div>

        <button type="submit">登録</button>

    </form>

    <%-- 登録結果メッセージ --%>
    <c:if test="${not empty resultMessage}">
        <p class="success">
            <c:out value="${resultMessage}" />
        </p>
    </c:if>

    <p>
        <a href="${pageContext.request.contextPath}/LoginServlet">
            ログイン画面へ
        </a>
    </p>
</body>
</html>
