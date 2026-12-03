import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import dao.ProductDAO;
import model.Product;

public class ProductSelectTest {
    // stepごとの動作確認処理　呼び出し用　main
    public static void main(String[] args) {
//        step2();    // 商品一覧表示    単純な select文
        step4();   //カテゴリー別商品一覧表示 join Timestamp型の利用
    }

    /**
     * step4 DAOを利用したデータベースアクセス
     */
    public static void step4() {
        System.out.println("\t\t\t--------------------------step4");
        // ProductDAOのオブジェクトを生成する
        ProductDAO dao = new ProductDAO();
        try {
            // 日時表示用フォーマッター設定
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

            // 4-1 DAOを呼び出して商品一覧を取得する
            System.out.println("\t\t\t4-1 findAll();");
            List<Product> productList = dao.findAll();
            // 商品リストの内容を表示
            displayProductList(productList, formatter);

            // 4-2 商品IDを指定して検索 ---------------------------------------------
            int searchId = 2;            // ブレンドコーヒー(M)

            System.out.println("\t\t\t4-2 findId(" + searchId + ")");
            productList = dao.findId(searchId);

            if (productList.size() > 0) {
                displayProductList(productList, formatter);
            }
            else {
                System.out.println("商品ID：" + searchId + " は見つかりませんでした！");
            }

            // 4-3 商品名を指定して検索 ---------------------------------------------
            String searchName = "ブレンドコーヒー";  // S・M・L の3件が見つかる

            System.out.println("\t\t\t4-3 findName(" + searchName + ")");
            productList = dao.findName(searchName);

            if (productList.size() > 0) {
                displayProductList(productList, formatter);
            }
            else {
                System.out.println("商品名：" + searchName + "は見つかりませんでした！");
            }

            // 4-4 カテゴリIDを指定して検索 -----------------------------------------
            int searchCategoryId = 2;

            System.out.println("\t\t\t4-4 findCategoryId(" + searchCategoryId + ")");
            productList = dao.findCategoryId(searchCategoryId);

            if (productList.size() > 0) {
                displayProductList(productList, formatter);
            }
            else {
                System.out.println("カテゴリID：" + searchCategoryId + "は見つかりませんでした！");
            }

        } catch (SQLException e) {
            // DAOから通知されたデータベースエラーを処理する
            System.out.println("商品情報の取得に失敗しました。");
            System.out.println("エラーコード：" + e.getErrorCode());
            System.out.println("エラー内容：" + e.getMessage());
            // 詳細なエラー情報を表示する
            e.printStackTrace();
        }
    }

    /**
     * Productリスト全件表示メソッド
     * 
     * @param productList 商品一覧リスト
     * @param formatter 日時のフォーマッター
     */
    public static void displayProductList(List<Product> productList,
            DateTimeFormatter formatter) {
        System.out.println("商品一覧");
        System.out.println("--------------------------------");
        // 商品データが0件かチェック場合
        if (!productList.isEmpty()) {
            for (Product product : productList) {
                System.out.println("商品ID：" + product.getId());
                System.out.println("カテゴリID：" + product.getCategoryId());
                System.out.println("カテゴリ名：" + product.getCategoryName());
                System.out.println("商品名：" + product.getName());
                System.out.println("サイズ：" + product.getSizeName());
                System.out.println("価格　：" + product.getPrice() + "円");
                System.out.println("販売状態：" + product.getSalesStatus());
                System.out.println("画像URL：" + product.getImageUrl());
                System.out.println("----------------------------");
            }
            // 商品件数を表示する
            System.out.println("商品件数：" + productList.size() + "件");
        }
        else {
            System.out.println("商品データが登録されていません。");
        }
    }

    /**
     * Step3 Productsクラス（JavaBeans）利用
     */
    public static void step3() {
        System.out.println("\t\t\t--------------------------step3");
        // Oracleデータベースへの接続情報
        // 自分の環境に合わせて変更する
        final String hostName    = "10.40.112.10";
        final String portNo      = "1521";
        final String serviceName = "dbsys.jz.jec.ac.jp";

        final String user     = "jz250113";
        final String password = "pass";

        final String url = "jdbc:oracle:thin:@" + hostName + ":" + portNo + "/" + serviceName;

        // 商品情報を取得するSQL
        String sql =
                """
                        SELECT P.ID,
                               P.CATEGORY_ID,
                               C.NAME           AS CATEGORY_NAME,
                               P.NAME,
                               P.SIZE_NAME,
                               PRICE,
                               P.SALES_STATUS,
                               P.IMAGE_URL
                        FROM PRODUCTS P
                        JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                        ORDER BY C.ID
                        """;

        System.out.println("sql\n" + sql);  // SQL表示

        // 検索した商品情報を格納するリスト
        List<Product> productList = new ArrayList<>();

        // データベースに接続してSQLを実行する
        try (Connection con = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery(sql)) {

            // 検索結果を1件ずつ取得する
            while (rs.next()) {
                // 商品情報を取得して引数ありコンストラクタで初期化してProductオブジェクトを生成する
                Product product = new Product(
                        rs.getInt("ID"),
                        rs.getInt("CATEGORY_ID"),
                        rs.getString("CATEGORY_NAME"),
                        rs.getString("NAME"),
                        rs.getString("SIZE_NAME"),
                        rs.getInt("PRICE"),
                        rs.getString("SALES_STATUS"),
                        rs.getString("IMAGE_URL"));
                // 生成したProductオブジェクトをリストに追加する
                productList.add(product);
            }
        } catch (SQLException e) {
            // データベース処理のエラーを表示する
            System.out.println("データベース処理でエラーが発生しました。");
            System.out.println("エラーコード：" + e.getErrorCode());
            System.out.println("エラー内容：" + e.getMessage());
            e.printStackTrace();

            // 検索処理に失敗したことが分かるように終了する
            return;
        }
        // データベースとの接続を閉じた後、リストの内容を表示する
        System.out.println("商品一覧");
        System.out.println("----------------------------");
        if (productList.isEmpty()) {
            // 商品データが0件の場合
            System.out.println("商品データが登録されていません。");
        }
        else {
            // リストから商品情報を1件ずつ取り出す
            for (Product product : productList) {
                System.out.println("商品ID：" + product.getId());
                System.out.println("カテゴリID：" + product.getCategoryId());
                System.out.println("カテゴリ名：" + product.getCategoryName());
                System.out.println("商品名：" + product.getName());
                System.out.println("サイズ：" + product.getSizeName());
                System.out.println("価格　：" + product.getPrice() + "円");
                System.out.println("販売状態：" + product.getSalesStatus());
                System.out.println("----------------------------");
            }
        }
        // 検索した商品件数を表示する
        System.out.println("商品件数：" + productList.size() + "件");
    }

    /**
     * step2b Oracleから商品一覧取得
     */
    public static void step2b() {
        System.out.println("\t\t\t--------------------------step2");
        // Oracleデータベースへの接続情報
        // 自分の環境に合わせて変更する
        final String hostName    = "10.40.112.10";          // 8号館地下サーバー
        final String portNo      = "1521";
        final String serviceName = "dbsys.jz.jec.ac.jp";

        final String user     = "JZ250113";                 // 個人用アカウント
        final String password = "pass";

        final String url = "jdbc:oracle:thin:@" + hostName + ":" + portNo + "/"
                + serviceName;

        // 実行するSQL文　テキストブロック """ を使った設定 
        //    複数行の文字列をそのまま記述できる。　"""の後は何も書いてはいけない
        String sql = """
                SELECT
                        P.ID,
                        P.CATEGORY_ID AS CATEGORY_ID,
                        C.NAME        AS CATEGORY_NAME,
                        P.NAME,
                        P.SIZE_NAME,
                        PRICE,
                        P.SALES_STATUS,
                        P.IMAGE_URL
                FROM PRODUCTS P
                JOIN CATEGORIES C ON P.CATEGORY_ID = C.ID
                ORDER BY C.ID, P.ID
                """;                    // この位置が先頭カラムとなる
        System.out.println("sql\n" + sql);

        // データベースに接続する
        // PreparedStatementとResultSetも使用後に自動的に閉じる
        try (Connection con = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("商品一覧");
            System.out.println("--------------------------------");

            // 検索結果が1件もない場合の判定
            boolean found = false;

            // 検索結果を1件ずつ取得する
            while (rs.next()) {

                found = true;

                // 各カラムの値を取得する
                int       id           = rs.getInt("ID");
                String    categoryName = rs.getString("CATEGORY_NAME");
                String    name         = rs.getString("NAME");
                String    sizeName     = rs.getString("SIZE_NAME");
                int       price        = rs.getInt("PRICE");
                String    salesStatus  = rs.getString("SALES_STATUS");

                // 取得した商品情報を表示する
                System.out.println("商品ID：" + id);
                System.out.println("カテゴリ:" + categoryName);
                System.out.println("商品名：" + name);
                System.out.println("サイズ：" + sizeName);
                System.out.println("価格　：" + price + "円");
                System.out.println("販売状態：" + salesStatus);
                System.out.println("--------------------------------");
            }

            // 商品データが存在しなかった場合
            if (!found) {
                System.out.println("商品データが登録されていません。");
            }

        } catch (SQLException e) {

            // SQL実行時やデータベース接続時のエラー処理
            System.out.println("データベース処理でエラーが発生しました。");
            System.out.println("エラーコード：" + e.getErrorCode());
            System.out.println("エラー内容：" + e.getMessage());

            // 詳細なエラー情報を表示する
            e.printStackTrace();
        }
    }

    /**
     * step2 Oracleから商品一覧取得
     */
    public static void step2() {
        System.out.println("\t\t\t--------------------------step2");
        // Oracleデータベースへの接続情報
        // 自分の環境に合わせて変更する
        final String hostName    = "10.40.112.10";          // 8号館地下サーバー
        final String portNo      = "1521";
        final String serviceName = "dbsys.jz.jec.ac.jp";

        final String user     = "JZ250113";                 // 個人用アカウント
        final String password = "pass";

        final String url = "jdbc:oracle:thin:@" + hostName + ":" + portNo + "/"
                + serviceName;

        // 実行するSQL文　テキストブロック """ を使った設定 
        //    複数行の文字列をそのまま記述できる。　"""の後は何も書いてはいけない
        String sql =
                """
                        SELECT
                            ID, NAME, PRICE
                        FROM
                            PRODUCTS
                        ORDER BY ID
                        """;                    // この位置が先頭カラムとなる
        System.out.println("sql\n" + sql);

        // データベースに接続する
        // PreparedStatementとResultSetも使用後に自動的に閉じる
        try (Connection con = DriverManager.getConnection(url, user, password);
                PreparedStatement stmt = con.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            System.out.println("商品一覧");
            System.out.println("--------------------------------");

            // 検索結果が1件もない場合の判定
            boolean found = false;

            // 検索結果を1件ずつ取得する
            while (rs.next()) {

                found = true;

                // 各カラムの値を取得する
                int    id    = rs.getInt("ID");
                String name  = rs.getString("NAME");
                int    price = rs.getInt("PRICE");

                // 取得した商品情報を表示する
                System.out.println("商品ID：" + id);
                System.out.println("商品名：" + name);
                System.out.println("価格　：" + price + "円");
                System.out.println("--------------------------------");
            }

            // 商品データが存在しなかった場合
            if (!found) {
                System.out.println("商品データが登録されていません。");
            }

        } catch (SQLException e) {

            // SQL実行時やデータベース接続時のエラー処理
            System.out.println("データベース処理でエラーが発生しました。");
            System.out.println("エラーコード：" + e.getErrorCode());
            System.out.println("エラー内容：" + e.getMessage());

            // 詳細なエラー情報を表示する
            e.printStackTrace();
        }
    }
}
