package controller;

import exception.AcessoNegadoException;
import exception.EntidadeNaoEncontradaException;
import exception.RegraNegocioException;
import model.entity.Usuario;
import model.repository.UsuarioRepository;
import model.service.AuthService;

public class AuthController {

    private UsuarioRepository usuarioRepository;
    private final AuthService authService;

    public AuthController(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
        this.authService = new AuthService(usuarioRepository);
    }

    public Usuario Login(String login, String senha){
        try{
            Usuario usuarioAutenticado = authService.autenticar(login, senha);

            System.out.println("Sucesso: " + usuarioAutenticado.getNome());
            return usuarioAutenticado;
        } catch (EntidadeNaoEncontradaException | AcessoNegadoException e){
            System.out.println("Falha no login: " + e.getMessage());
            return null;
        }
    }
}
