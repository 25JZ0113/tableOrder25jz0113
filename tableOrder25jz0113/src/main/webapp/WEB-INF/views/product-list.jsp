<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%-- JSTL Coreライブラリを使用する --%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<title>商品一覧</title>
</head>

<body>

<h1>カテゴリ別商品一覧</h1>

<%-- カテゴリの切り替え(選んでいるカテゴリは太字) --%>
<p>
    <c:choose>
        <c:when test="${selectedCategoryId == 0}"><b>すべて</b></c:when>
        <c:otherwise>
            <a href="${pageContext.request.contextPath}/ProductListServlet">すべて</a>
        </c:otherwise>
    </c:choose>
    <c:forEach var="category" items="${categoryMap}">
        |
        <c:choose>
            <c:when test="${category.key == selectedCategoryId}">
                <b><c:out value="${category.value}"/></b>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/ProductListServlet?categoryId=${category.key}"><c:out value="${category.value}"/></a>
            </c:otherwise>
        </c:choose>
    </c:forEach>
</p>

<%-- 商品が存在しない場合 --%>
<c:if test="${empty productList}">
    <p>商品が登録されていません。</p>
</c:if>

<%-- 商品が存在する場合 --%>
<c:if test="${not empty productList}">
    <table border="1">
        <%-- テーブルの見出し --%>
        <tr>
            <th>ID</th>
            <th>画像</th>
            <th>商品名</th>
            <th>価格</th>
            <th>販売状態</th>
        </tr>

        <%-- 商品一覧を1件ずつ表示する --%>
        <c:forEach var="product" items="${productList}">
            <%-- カテゴリが変わったところに、カテゴリ名の見出し行を入れる --%>
            <c:if test="${product.categoryId != prevCategoryId}">
                <tr>
                    <th colspan="5" align="left"><c:out value="${product.categoryName}"/></th>
                </tr>
                <c:set var="prevCategoryId" value="${product.categoryId}"/>
            </c:if>
            <tr>
                <td><c:out value="${product.id}"/></td>

                <%-- 商品画像を表示する --%>
                <td>
                    <c:choose>
                        <%-- 画像URLが設定されている場合 --%>
                        <c:when test="${not empty product.imageUrl}">
                            <img src="${pageContext.request.contextPath}/images/${product.imageUrl}"
                                 alt="<c:out value='${product.name}'/>" class="product-image">
                        </c:when>
                        <%-- 画像URLが未設定の場合 --%>
                        <c:otherwise>
                            <span>画像なし</span>
                        </c:otherwise>
                    </c:choose>
                </td>

                <%-- サイズがある商品は「商品名(M)」のように表示する --%>
                <td>
                    <c:out value="${product.name}"/>
                    <c:if test="${not empty product.sizeName}">(<c:out value="${product.sizeName}"/>)</c:if>
                </td>

                <td class="price">
                    <fmt:formatNumber value="${product.price}" pattern="#,##0"/> 円
                </td>

                <td><c:out value="${product.salesStatus}"/></td>
            </tr>
        </c:forEach>
    </table>
</c:if>

<p>
    <a href="${pageContext.request.contextPath}/LoginServlet">ログイン画面</a>
</p>

</body>
</html>
