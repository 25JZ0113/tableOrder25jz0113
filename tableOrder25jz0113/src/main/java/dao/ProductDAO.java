package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import db.DBManager;
import model.Product;

/**
 * 商品テーブル(PRODUCTS)にアクセスするクラス
 * テーブルの形は G08(OrderSystem)の SQL に合わせている
 * (SIZE_NAME・SALES_STATUS があり、CREATE_DATE はない)
 */
public class ProductDAO {

    /**
     * 商品一覧を取得するメソッド
     *
     * @return 商品一覧リスト(カテゴリ名付き)
     * @throws SQLException データベースアクセスエラー
     */
    public List<Product> findAll() throws SQLException {
        // 商品一覧を取得するSQL
        // 商品テーブルとカテゴリテーブルを結合する
        final String sql = """
                SELECT  P.ID,
                        P.CATEGORY_ID,
                        C.NAME          AS CATEGORY_NAME,
                        P.NAME,
                        P.SIZE_NAME,
                        P.PRICE,
                        P.SALES_STATUS,
                        P.IMAGE_URL
                FROM PRODUCTS P
                JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                ORDER BY C.ID, P.ID
                """;
        // 検索結果を格納するリスト
        List<Product> productList = new ArrayList<>();

        // データベースに接続してSQLを実行する
        try (Connection con = DBManager.getConnection();
                // SQL実行の準備
                PreparedStatement pstmt = con.prepareStatement(sql);
                // SQLを実行して検索結果を取得
                ResultSet rs = pstmt.executeQuery()) {

            // 検索結果を1件ずつ取得し、商品オブジェクトにしてリストに追加する
            while (rs.next()) {
                productList.add(toProduct(rs));
            }
        }
        // 取得した商品一覧を呼び出し元に返す
        return productList;
    }

    /**
     * 商品IDを指定して商品情報を取得する
     *
     * @param id 商品ID
     * @return 商品情報リスト
     * @throws SQLException データベースアクセスエラー
     */
    public List<Product> findId(int id) throws SQLException {

        // 商品IDを条件にして商品情報を取得するSQL
        final String sql = """
                SELECT P.ID,
                       P.CATEGORY_ID,
                       C.NAME          AS CATEGORY_NAME,
                       P.NAME,
                       P.SIZE_NAME,
                       P.PRICE,
                       P.SALES_STATUS,
                       P.IMAGE_URL
                FROM PRODUCTS P
                JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                WHERE P.ID = ?
                """;

        List<Product> productList = new ArrayList<Product>();
        // データベースに接続し、SQLを実行する
        try (Connection con = DBManager.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // SQLの「?」に商品IDを設定する
            pstmt.setInt(1, id);

            // SQLを実行して検索結果を取得する
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    productList.add(toProduct(rs));
                }
            }
            // 取得した商品一覧を呼び出し元に返す
            return productList;
        }
    }

    /**
     * 商品名を指定して商品情報を取得する(Step4 追加課題 4-3)
     * サイズ違いの商品(S・M・L)は同じ商品名なので、すべて見つかる
     *
     * @param name 商品名
     * @return 商品情報リスト
     * @throws SQLException データベースアクセスエラー
     */
    public List<Product> findName(String name) throws SQLException {

        // 商品名を条件にして商品情報を取得するSQL
        final String sql = """
                SELECT P.ID,
                       P.CATEGORY_ID,
                       C.NAME          AS CATEGORY_NAME,
                       P.NAME,
                       P.SIZE_NAME,
                       P.PRICE,
                       P.SALES_STATUS,
                       P.IMAGE_URL
                FROM PRODUCTS P
                JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                WHERE P.NAME = ?
                ORDER BY P.ID
                """;

        List<Product> productList = new ArrayList<Product>();
        // データベースに接続し、SQLを実行する
        try (Connection con = DBManager.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // SQLの「?」に商品名を設定する
            pstmt.setString(1, name);

            // SQLを実行して検索結果を取得する
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    productList.add(toProduct(rs));
                }
            }
            // 取得した商品一覧を呼び出し元に返す
            return productList;
        }
    }

    /**
     * カテゴリIDを指定して商品情報を取得する(Step4 追加課題 4-4)
     *
     * @param categoryId カテゴリID
     * @return 商品情報リスト
     * @throws SQLException データベースアクセスエラー
     */
    public List<Product> findCategoryId(int categoryId) throws SQLException {

        // カテゴリIDを条件にして商品情報を取得するSQL
        final String sql = """
                SELECT P.ID,
                       P.CATEGORY_ID,
                       C.NAME          AS CATEGORY_NAME,
                       P.NAME,
                       P.SIZE_NAME,
                       P.PRICE,
                       P.SALES_STATUS,
                       P.IMAGE_URL
                FROM PRODUCTS P
                JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                WHERE P.CATEGORY_ID = ?
                ORDER BY P.ID
                """;

        List<Product> productList = new ArrayList<Product>();
        // データベースに接続し、SQLを実行する
        try (Connection con = DBManager.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // SQLの「?」にカテゴリIDを設定する
            pstmt.setInt(1, categoryId);

            // SQLを実行して検索結果を取得する
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    productList.add(toProduct(rs));
                }
            }
            // 取得した商品一覧を呼び出し元に返す
            return productList;
        }
    }

    /**
     * 検索結果の今の行から Product オブジェクトを作る
     * (4つの検索メソッドで同じ処理なので、1か所にまとめている)
     *
     * @param rs 検索結果
     * @return 商品オブジェクト
     * @throws SQLException データベースアクセスエラー
     */
    private Product toProduct(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("ID"),
                rs.getInt("CATEGORY_ID"),
                rs.getString("CATEGORY_NAME"),
                rs.getString("NAME"),
                rs.getString("SIZE_NAME"),
                rs.getInt("PRICE"),
                rs.getString("SALES_STATUS"),
                rs.getString("IMAGE_URL"));
    }
}
