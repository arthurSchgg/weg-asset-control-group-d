package controller;

public class AuthController {

    private AuthRepository authRepository;
    private final AuthService authService = new AuthService();

    public AuthController(AuthRepository authRepository){
        this.authRepository = authRepository;
    }
}
