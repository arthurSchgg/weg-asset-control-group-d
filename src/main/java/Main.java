import controller.AtivoController;
import controller.SetorController;
import model.repository.AtivoRepository;
import model.repository.SetorRepository;
import model.service.AtivoService;
import model.service.SetorService;
import view.AtivoView;
import view.LoginView;
import view.SetorView;

public class Main {

    public static void main(String[] args) {

        /*
        SetorRepository setorRepository = new SetorRepository();
        AtivoRepository ativoRepository = new AtivoRepository();

        AtivoService ativoService = new AtivoService(ativoRepository);
        SetorService setorService = new SetorService(setorRepository, ativoService);

        SetorController setorController = new SetorController(setorService);
        AtivoController ativoController = new AtivoController(ativoService);

        // Inicialização das views
        SetorView setorView = new SetorView(setorController);
        AtivoView ativoView = new AtivoView(ativoController, setorController);

        // Exibição do menu principal
        LoginView menuPrincipal = new LoginView();
        menuPrincipal.exibirMenu();
        */
    }

}
