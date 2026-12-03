package controller;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.ProductDAO;
import model.Product;

/**
 * Servlet implementation class ProductListServlet
 */
@WebServlet("/ProductListServlet")
public class ProductListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * @see HttpServlet#HttpServlet()
     */
    public ProductListServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // DAOを生成する
            ProductDAO dao = new ProductDAO();
            // 全商品を取得する(カテゴリ順に並んでいる)
            List<Product> allProducts = dao.findAll();

            // 全商品からカテゴリの一覧(ID → カテゴリ名)を作る。画面上部のカテゴリ切り替えに使う
            Map<Integer, String> categoryMap = new LinkedHashMap<>();
            for (Product product : allProducts) {
                categoryMap.putIfAbsent(product.getCategoryId(), product.getCategoryName());
            }

            // カテゴリが選ばれていれば、そのカテゴリの商品だけを取得する
            int categoryId = 0;
            String categoryParam = request.getParameter("categoryId");
            if (categoryParam != null) {
                try {
                    categoryId = Integer.parseInt(categoryParam);
                } catch (NumberFormatException e) {
                    categoryId = 0;     // 数字でなければ「すべて」を表示する
                }
            }
            List<Product> productList;
            if (categoryMap.containsKey(categoryId)) {
                productList = dao.findCategoryId(categoryId);
            }
            else {
                categoryId  = 0;
                productList = allProducts;
            }
            // 取得件数を表示する
            System.out.println("商品取得件数：" + productList.size());
            // 商品情報を1件ずつ表示する
            for (Product product : productList) {
                System.out.println(
                        product.getId() + " : "
                                + product.getName() + " : "
                                + product.getPrice() + "円");
            }
            // 商品一覧・カテゴリ一覧・選んでいるカテゴリをリクエストスコープに格納する
            request.setAttribute("productList", productList);
            request.setAttribute("categoryMap", categoryMap);
            request.setAttribute("selectedCategoryId", categoryId);
            // JSPに処理を転送する
            request.getRequestDispatcher(
                    "/WEB-INF/views/product-list.jsp").forward(request, response);

        } catch (Exception e) {
            // エラー内容をTomcatのコンソールに出力する
            e.printStackTrace();

            // Servletの例外として通知する
            throw new ServletException(
                    "商品一覧の取得に失敗しました。", e);
        }
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // TODO Auto-generated method stub
        doGet(request, response);
    }

}
