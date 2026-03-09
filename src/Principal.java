
import dao.UsuarioDAO;
import model.Usuario;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        
        int opcao;
        
        do {
            System.out.println("\n=== SISTEMA DE CADASTRO DE USUÁRIOS ===");
            System.out.println("1 - Listar usuários");
            System.out.println("2 - Inserir usuário");
            System.out.println("3 - Atualizar usuário");
            System.out.println("4 - Excluir usuário");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    listarUsuarios(usuarioDAO);
                    break;
                    
                case 2:
                    inserirUsuario(usuarioDAO, scanner);
                    break;
                    
                case 3:
                    atualizarUsuario(usuarioDAO, scanner);
                    break;
                    
                case 4:
                    excluirUsuario(usuarioDAO, scanner);
                    break;
                    
                case 5:
                    System.out.println("Saindo do sistema...");
                    usuarioDAO.fecharConexao();
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (opcao != 5);
        
        scanner.close();
    }
    
    private static void listarUsuarios(UsuarioDAO usuarioDAO) {
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        List<Usuario> usuarios = usuarioDAO.listar();
        
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado!");
        } else {
            for (Usuario u : usuarios) {
                System.out.println(u);
            }
        }
    }
    
    private static void inserirUsuario(UsuarioDAO usuarioDAO, Scanner scanner) {
        System.out.println("\n--- INSERIR NOVO USUÁRIO ---");
        
        Usuario usuario = new Usuario();
        
        System.out.print("Código: ");
        usuario.setCodigo(scanner.nextInt());
        scanner.nextLine();
        
        System.out.print("Login: ");
        usuario.setLogin(scanner.nextLine());
        
        System.out.print("Senha: ");
        usuario.setSenha(scanner.nextLine());
        
        System.out.print("Sexo (M/F): ");
        usuario.setSexo(scanner.nextLine().toUpperCase().charAt(0));
        
        usuarioDAO.inserir(usuario);
    }
    
    private static void atualizarUsuario(UsuarioDAO usuarioDAO, Scanner scanner) {
        System.out.println("\n--- ATUALIZAR USUÁRIO ---");
        
        System.out.print("Digite o código do usuário: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();
        
        Usuario usuario = usuarioDAO.buscarPorCodigo(codigo);
        
        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }
        
        System.out.println("Dados atuais: " + usuario);
        System.out.println("Deixe em branco para manter o valor atual");
        
        System.out.print("Novo login (" + usuario.getLogin() + "): ");
        String login = scanner.nextLine();
        if (!login.isEmpty()) {
            usuario.setLogin(login);
        }
        
        System.out.print("Nova senha: ");
        String senha = scanner.nextLine();
        if (!senha.isEmpty()) {
            usuario.setSenha(senha);
        }
        
        System.out.print("Novo sexo (" + usuario.getSexo() + "): ");
        String sexo = scanner.nextLine();
        if (!sexo.isEmpty()) {
            usuario.setSexo(sexo.toUpperCase().charAt(0));
        }
        
        usuarioDAO.atualizar(usuario);
    }
    
    private static void excluirUsuario(UsuarioDAO usuarioDAO, Scanner scanner) {
        System.out.println("\n--- EXCLUIR USUÁRIO ---");
        
        System.out.print("Digite o código do usuário: ");
        int codigo = scanner.nextInt();
        
        System.out.print("Tem certeza? (S/N): ");
        String confirmacao = scanner.next().toUpperCase();
        
        if (confirmacao.equals("S")) {
            usuarioDAO.excluir(codigo);
        } else {
            System.out.println("Operação cancelada!");
        }
    }
}