package br.com.snoosegosse.bibliotecajogos_a3;

/**
 *
 * @author gusta
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class JogoDAO {

    /**
     * Método responsável por pegar um objeto Jogo e fazer o INSERT no banco de
     * dados.
     */
    public void cadastrar(Jogo jogo) {

        // 1. O comando SQL com "?" no lugar dos valores. Isso protege contra hackers (SQL Injection)
        String sql = "INSERT INTO jogos (titulo, plataforma, genero, lista_tipo, favorito, progresso) VALUES (?, ?, ?, ?, ?, ?)";

        // 2. Abre a conexão com o banco
        Connection conn = Conexao.conectar();

        if (conn != null) {

            try {

                // 3. Prepara o comando
                PreparedStatement stmt = conn.prepareStatement(sql);

                // 4. Substitui cada "?" pelos dados que vierem da interface gráfica
                stmt.setString(1, jogo.getNome());
                stmt.setString(2, jogo.getPlataforma());
                stmt.setString(3, jogo.getGenero());
                stmt.setString(4, jogo.getWishlistLabel()); // Já pega "Lista de desejos" ou "Minha Biblioteca"
                stmt.setBoolean(5, jogo.isFavorito()); // O Java converte true/false para 1/0 do TINYINT do MySQL
                stmt.setString(6, jogo.getProgresso());

                // 5. Executa a inserção no banco de dados 
                stmt.execute();

                // 6. Fecha as portas
                stmt.close();
                conn.close();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null,
                        "Erro ao salvar jogo no banco de dados:\n" + e.getMessage(),
                        "Erro de SQL",
                        JOptionPane.ERROR_MESSAGE);
            }

        }

    }

    /**
     * Método responsável por buscar todos os jogos no banco de dados e devolver
     * uma Lista.
     */
    public java.util.ArrayList<Jogo> listarJogos() {
        java.util.ArrayList<Jogo> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM jogos";

        Connection conn = Conexao.conectar();

        if (conn != null) {
            try {
                PreparedStatement stmt = conn.prepareStatement(sql);
                // O ResultSet guarda a "tabela" inteira que o MySQL devolveu
                java.sql.ResultSet rs = stmt.executeQuery();

                // Enquanto houver uma próxima linha na tabela, ele continua lendo
                while (rs.next()) {
                    // Monta a "caixinha" do jogo com os dados daquela linha
                    Jogo jogo = new Jogo(
                            rs.getString("titulo"),
                            rs.getString("plataforma"),
                            rs.getString("genero"),
                            rs.getString("progresso"),
                            rs.getBoolean("favorito"),
                            rs.getString("lista_tipo").equals("Lista de desejos")
                    );

                    // Adiciona o jogo na lista
                    jogo.setId(rs.getInt("id"));
                    lista.add(jogo);
                }

                rs.close();
                stmt.close();
                conn.close();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro ao buscar jogos: " + e.getMessage());
            }
        }
        return lista;
    }

    /**
     * Método responsável por deletar um jogo do banco usando o ID único dele.
     */
    public void excluir(int id) {
        String sql = "DELETE FROM jogos WHERE id = ?";
        Connection conn = Conexao.conectar();

        if (conn != null) {
            try {
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, id); // Troca a interrogação pelo ID que queremos apagar
                stmt.execute();

                stmt.close();
                conn.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro ao excluir: " + e.getMessage());
            }
        }
    }
    
    
    /**
     * Método responsável por atualizar apenas o status de favorito de um jogo.
     */
    
    public void favoritar(int id, boolean isFavorito) {
        
        String sql = "UPDATE jogos SET favorito = ? WHERE id = ?";
        
        Connection conn = Conexao.conectar();
        
        if (conn != null) {
            try {
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setBoolean(1, isFavorito);
                stmt.setInt(2, id); 
                stmt.execute();
                
                stmt.close();
                conn.close();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro ao favoritar: " + e.getMessage());
            }
        }
    }
    
    
    /**
     * Método responsável por atualizar todos os dados de um jogo existente no banco.
     */
    public void atualizar(Jogo jogo) {
        // Comando SQL para atualizar os campos ONDE o id for igual ao do nosso jogo
        String sql = "UPDATE jogos SET titulo = ?, plataforma = ?, genero = ?, lista_tipo = ?, favorito = ?, progresso = ? WHERE id = ?";
        
        java.sql.Connection conn = Conexao.conectar();
        
        if (conn != null) {
            try {
                java.sql.PreparedStatement stmt = conn.prepareStatement(sql);
                
                // Preenchendo as interrogações na ordem
                stmt.setString(1, jogo.getNome());
                stmt.setString(2, jogo.getPlataforma());
                stmt.setString(3, jogo.getGenero());
                stmt.setString(4, jogo.getWishlistLabel());
                stmt.setBoolean(5, jogo.isFavorito());
                stmt.setString(6, jogo.getProgresso());
                
                // Diz qual ID vai ser alterado
                stmt.setInt(7, jogo.getId()); 
                
                stmt.execute();
                
                stmt.close();
                conn.close();
            } catch (java.sql.SQLException e) {
                javax.swing.JOptionPane.showMessageDialog(null, "Erro ao atualizar jogo: " + e.getMessage());
            }
        }
    }

}
