package br.com.snoosegosse.bibliotecajogos_a3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.prefs.Preferences;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;

public class Conexao {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/db_games?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";

    private static Preferences prefs = Preferences.userNodeForPackage(Conexao.class);

    // 2. Tenta ler a senha do caderninho. Se não existir nada lá, ele usa "" (vazio)
    private static String password = prefs.get("db_password", "");

    public static Connection conectar() {
        try {
            Connection conexao = DriverManager.getConnection(URL, USER, password);
            System.out.println("Conexão com db_games estabelecida com sucesso!");
            return conexao;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1045 || e.getMessage().contains("Access denied")) {

                JPasswordField campoSenha = new JPasswordField();
                int acao = JOptionPane.showConfirmDialog(null, campoSenha,
                        "Acesso Negado. Digite a senha do MySQL (Usuário: root):",
                        JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);

                if (acao == JOptionPane.OK_OPTION) {
                    password = new String(campoSenha.getPassword());

                    prefs.put("db_password", password);

                    return conectar();
                }

            } else {
                JOptionPane.showMessageDialog(null,
                        "Erro de infraestrutura:\n" + e.getMessage(),
                        "Falha de Comunicação",
                        JOptionPane.ERROR_MESSAGE);
            }
            return null;
        }
    }
}
