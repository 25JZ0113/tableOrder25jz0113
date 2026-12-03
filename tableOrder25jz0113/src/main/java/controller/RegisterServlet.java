package controller;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import dao.UserDAO;
import logic.AuthLogic;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserDAO     userDAO          = new UserDAO();
    private final AuthLogic   authLogic        = new AuthLogic();

    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
    }

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/register.jsp")
                .forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        // フォームから入力値を取得
        String loginId         = request.getParameter("loginId");
        String name            = request.getParameter("name");
        String password        = request.getParameter("password");
        String passwordConfirm = request.getParameter("passwordConfirm");

        // 入力値の前後の空白を除去
        loginId = loginId == null ? "" : loginId.trim();
        name    = name == null ? "" : name.trim();

        // パスワードと確認用パスワードが一致するか確認
        if (!password.equals(passwordConfirm)) {
            showError(request, response, "パスワードが一致しません。");
            return;
        }

        // パスワードの最低文字数を確認
        if (password.length() < 4) {
            showError(request, response, "パスワードは4文字以上にしてください。");
            return;
        }

        try {
            // BCryptでハッシュ化
            String passwordHash = authLogic.hashPassword(password);

            // ハッシュ値をDBに登録
            boolean result = userDAO.insert(loginId, passwordHash, name);

            // 登録結果を設定して登録画面に戻す
            if (result) {
                request.setAttribute("resultMessage", "[" + loginId + "] 登録成功しました");
                request.getRequestDispatcher("/WEB-INF/views/register.jsp")
                        .forward(request, response);
            }
            else {
                showError(request, response, "ユーザー登録に失敗しました。");
            }
        } catch (SQLException e) {
            // エラー内容をTomcatのコンソールに出力する
            e.printStackTrace();
            showError(request, response, "登録処理でエラーが発生しました。");
        }
    }

    /**
     * エラーメッセージを設定して登録画面に戻す
     */
    private void showError(HttpServletRequest request,
            HttpServletResponse response,
            String message)
            throws ServletException, IOException {

        request.setAttribute("resultMessage", message);
        request.getRequestDispatcher("/WEB-INF/views/register.jsp")
                .forward(request, response);
    }
}
