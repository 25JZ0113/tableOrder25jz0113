<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <title>ダッシュボード</title>
</head>
<body>
    <h1>ダッシュボード</h1>

    <p><c:out value="${resultMessage}" /></p>
    <%-- セッションに保存したログイン情報(パスワードは保存していない) --%>
    <p><c:out value="[${loginId}][${loginUserName}][${loginUserRole}]" /></p>

    <p>
        <a href="${pageContext.request.contextPath}/ProductListServlet">
            カテゴリ別商品一覧
        </a>
    </p>
    <p>
        <a href="${pageContext.request.contextPath}/LoginServlet">
            ログイン画面
        </a>
    </p>
    <p>
        <a href="${pageContext.request.contextPath}/RegisterServlet">
            新規ユーザー登録
        </a>
    </p>
</body>
</html>
