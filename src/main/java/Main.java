import controller.*;
import exception.auth.AcessoNegadoException;
import model.entity.Usuario;
import model.repository.*;
import model.service.*;
import view.*;

public class Main {

    public static void main(String[] args) {

        UsuarioRepository usuarioRepository = new UsuarioRepository();
        SetorRepository setorRepository = new SetorRepository();
        AtivoRepository ativoRepository = new AtivoRepository();

        UsuarioService usuarioService = new UsuarioService(usuarioRepository);
        AtivoService ativoService = new AtivoService(ativoRepository);
        SetorService setorService = new SetorService(setorRepository, ativoService);

        UsuarioController usuarioController = new UsuarioController(usuarioService);
        SetorController setorController = new SetorController(setorService);
        AtivoController ativoController = new AtivoController(ativoService);
        AuthController authController = new AuthController(usuarioRepository);

        SetorView setorView = new SetorView(setorController);
        AtivoView ativoView = new AtivoView(ativoController);

        // Exibição do menu principal
        LoginView loginView = new LoginView();
        loginView.setAuthController(authController);
        SistemaView menuPrincipal = new SistemaView(loginView, usuarioController);

        try {
            Usuario usuarioLogado = null;


            while (usuarioLogado == null) {
                usuarioLogado = menuPrincipal.iniciarSistema();

                if (usuarioLogado == null) {
                    System.out.println("\n[!] Tente novamente.\n");
                }
            }

            menuPrincipal.direcionarUsuario(usuarioLogado.getPerfilAcesso().toString());

        } catch (Exception e) {
            System.out.println("Erro crítico no sistema: " + e.getMessage());
        }
    }
}