package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBManager {
    // データベース接続情報
    private static final String HOST_NAME    = "10.40.112.10";
    private static final String PORT_NO      = "1521";
    private static final String SERVICE_NAME = "dbsys.jz.jec.ac.jp";
    private static final String USER         = "jz250113";
    private static final String PASSWORD     = "pass";
    // JDBC接続URL
    private static final String URL =
            "jdbc:oracle:thin:@" + HOST_NAME + ":" + PORT_NO + "/" + SERVICE_NAME;

    /**
     * データベースに接続する
     *
     * @return データベース接続情報
     * @throws SQLException データベース接続エラー
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Oracle JDBCドライバを明示的に読み込む
            Class.forName("oracle.jdbc.OracleDriver");

        } catch (ClassNotFoundException e) {
            // ドライバJARが見つからない場合
            throw new SQLException(
                    "Oracle JDBCドライバが見つかりません。"
                            + "ojdbc11.jarの配置を確認してください。",
                    e);
        }
        // Oracleデータベースに接続してConnectionを返す
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
