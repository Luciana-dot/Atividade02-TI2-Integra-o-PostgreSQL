
import model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private Connection connection;

    public UsuarioDAO() {
        try {
            Class.forName("org.postgresql.Driver");
            
            String url = "jdbc:postgresql://localhost:5432/teste";
            String user = "Luciana-dot";
            String password = "Padrao@01";
            
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Conectado ao banco de dados!");
            
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC não encontrado!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco!");
            e.printStackTrace();
        }
    }

    public void inserir(Usuario usuario) {
        String sql = "INSERT INTO usuario (codigo, login, senha, sexo) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, usuario.getCodigo());
            stmt.setString(2, usuario.getLogin());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, String.valueOf(usuario.getSexo()));
            
            stmt.executeUpdate();
            System.out.println("Usuário inserido com sucesso!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao inserir usuário!");
            e.printStackTrace();
        }
    }
    
    public List<Usuario> listar() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario ORDER BY codigo";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setCodigo(rs.getInt("codigo"));
                usuario.setLogin(rs.getString("login"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setSexo(rs.getString("sexo").charAt(0));
                
                usuarios.add(usuario);
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao listar usuários!");
            e.printStackTrace();
        }
        
        return usuarios;
    }
    
    public void atualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET login = ?, senha = ?, sexo = ? WHERE codigo = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, usuario.getLogin());
            stmt.setString(2, usuario.getSenha());
            stmt.setString(3, String.valueOf(usuario.getSexo()));
            stmt.setInt(4, usuario.getCodigo());
            
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Usuário atualizado com sucesso!");
            } else {
                System.out.println("Usuário não encontrado!");
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar usuário!");
            e.printStackTrace();
        }
    }
    
    public void excluir(int codigo) {
        String sql = "DELETE FROM usuario WHERE codigo = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            
            int linhasAfetadas = stmt.executeUpdate();
            if (linhasAfetadas > 0) {
                System.out.println("Usuário excluído com sucesso!");
            } else {
                System.out.println("Usuário não encontrado!");
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao excluir usuário!");
            e.printStackTrace();
        }
    }
    
    public Usuario buscarPorCodigo(int codigo) {
        String sql = "SELECT * FROM usuario WHERE codigo = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setCodigo(rs.getInt("codigo"));
                usuario.setLogin(rs.getString("login"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setSexo(rs.getString("sexo").charAt(0));
                return usuario;
            }
            
        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuário!");
            e.printStackTrace();
        }
        
        return null;
    }
    
    public void fecharConexao() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexão fechada!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}