import controller.*;
import model.repository.*;
import model.service.*;
import view.*;

public class Main {

    public static void main(String[] args) {

        UsuarioRepository usuarioRepository = new UsuarioRepository();
        SetorRepository setorRepository = new SetorRepository();
        AtivoRepository ativoRepository = new AtivoRepository();

        UsuarioService usuarioService = new UsuarioService();
        AtivoService ativoService = new AtivoService(ativoRepository);
        SetorService setorService = new SetorService(setorRepository, ativoService);

        UsuarioController usuarioController = new UsuarioController(usuarioRepository);
        SetorController setorController = new SetorController(setorService);
        AtivoController ativoController = new AtivoController(ativoService);
        AuthController authController = new AuthController(usuarioRepository);

        SetorView setorView = new SetorView(setorController);
        AtivoView ativoView = new AtivoView(ativoController);

        // Exibição do menu principal
        LoginView loginView = new LoginView();
        loginView.setAuthController(authController);
        SistemaView menuPrincipal = new SistemaView(loginView, usuarioController);

        menuPrincipal.iniciarSistema();
        menuPrincipal.direcionarUsuario(authController.Login("admin", "12345678").getNivelAcesso().toString());

    }

}
