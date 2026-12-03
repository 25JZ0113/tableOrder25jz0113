package logic;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class AuthLogic {
    // BCryptの強度（計算コスト）
    // 数値を大きくすると安全性が高まる一方、処理時間も長くなる
    private static final int STRENGTH = 10;

    // BCryptのエンコーダー
    private final BCryptPasswordEncoder encoder;

    /**
     * コンストラクタ
     * BCryptPasswordEncoderを初期化する
     */
    public AuthLogic() {
        this.encoder = new BCryptPasswordEncoder(STRENGTH);
    }

    /**
     * パスワードをBCryptでハッシュ化する
     *
     * @param password 入力されたパスワード
     * @return ハッシュ化されたパスワード
     */
    public String hashPassword(String password) {
        // BCryptでハッシュ化
        return encoder.encode(password);
    }

    /**
     * 入力されたパスワードと保存済みハッシュ値を照合する
     *
     * @param password 入力されたパスワード
     * @param passwordHash DBに保存されているハッシュ値
     * @return 一致すればtrue
     */
    public boolean checkPassword(String password, String passwordHash) {
        // BCryptで照合する
        return encoder.matches(password, passwordHash);
    }

    public static void main(String[] args) {
        AuthLogic authLogic = new AuthLogic();

        // テスト用パスワード
        String password1 = "Password123";
        String password2 = "Password123";
        // パスワードをハッシュ化
        String hash1 = authLogic.hashPassword(password1);
        String hash2 = authLogic.hashPassword(password2);

        System.out.println("ハッシュ値1：" + hash1);
        System.out.println("ハッシュ値2：" + hash2);
        // 正しいパスワードで照合
        System.out.println("正しいパスワードで比較：" +
                authLogic.checkPassword(password1, hash1));

        // 間違ったパスワードで照合
        System.out.println("間違ったパスワードで比較：" +
                authLogic.checkPassword("WrongPassword", hash1));
        // 生成時とは異なるハッシュで照合
        System.out.println("生成時とは異なるハッシュ(パスワードは同じ)で比較：" +
                authLogic.checkPassword(password2, hash1));
    }
}
