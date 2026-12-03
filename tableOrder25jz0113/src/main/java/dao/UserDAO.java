package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import db.DBManager;
import model.User;

public class UserDAO {
    /**
     * ユーザーを登録する
     *
     * @param loginId ログインID
     * @param passwordHash BCryptでハッシュ化したパスワード
     * @param name ユーザー名
     * @return 登録できた場合はtrue
     */
    public boolean insert(String loginId, String passwordHash, String name)
            throws SQLException {

        // IDはシーケンス、登録日時はSYSDATEで設定する
        // 列名と値は G08 のテーブルに合わせる(CREATED_DATETIME、権限・状態は日本語)
        String sql = """
                INSERT INTO USERS (
                    ID, LOGIN_ID, PASSWORD, NAME, ROLE, STATUS, CREATED_DATETIME
                )
                VALUES (
                    SEQ_USERS.NEXTVAL, ?, ?, ?, '管理者', '利用中', SYSDATE
                )
                """;
        // DBManagerからDB接続を取得
        try (Connection con = DBManager.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)) {
            // SQLのプレースホルダーに値を設定
            ps.setString(1, loginId);
            ps.setString(2, passwordHash);
            ps.setString(3, name);

            // 1件登録できたか確認
            return ps.executeUpdate() == 1;
        }
    }

    /**
     * ログインIDからユーザー情報を取得する(講義 10.4.1)
     *
     * @param loginId ログインID
     * @return User情報 見つからなければ null
     * @throws SQLException データベースアクセスエラー
     */
    public User findByLoginId(String loginId)
            throws SQLException {

        String sql = """
                SELECT ID, LOGIN_ID, PASSWORD, NAME, ROLE, STATUS
                FROM USERS
                WHERE LOGIN_ID = ?
                """;

        try (Connection con = DBManager.getConnection();
                PreparedStatement pstmt = con.prepareStatement(sql)) {

            // 検索条件を設定
            pstmt.setString(1, loginId);

            try (ResultSet rs = pstmt.executeQuery()) {
                // 該当ユーザーが存在しない場合
                if (!rs.next()) {
                    return null;
                }

                // 検索結果をJavaBeanに格納
                User user = new User();
                user.setId(rs.getInt("ID"));
                user.setLoginId(rs.getString("LOGIN_ID"));
                user.setPassword(rs.getString("PASSWORD"));
                user.setName(rs.getString("NAME"));
                user.setRole(rs.getString("ROLE"));
                user.setStatus(rs.getString("STATUS"));

                return user;
            }
        }
    }
}
