package model.service;

import exception.auth.AcessoNegadoException;
import exception.entity.comum.EntidadeNaoEncontradaException;
import exception.business.RegraNegocioException;
import model.entity.Usuario;
import model.enums.PerfilAcesso;
import model.repository.UsuarioRepository;

public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final String admLogin = "admin";
    private final String admSenha = "12345678";

    public AuthService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
        usuarioRepository.salvar(new Usuario("Admin", "admin", "12345678", true, PerfilAcesso.ADMINISTRADOR));
    }

    public Usuario autenticar(String login, String senha) throws EntidadeNaoEncontradaException {

        if(login == null || login.isBlank() || senha == null || senha.isBlank()){
            throw new RegraNegocioException("Login e senha são obrigatórios!");
        }

        if(admLogin.equals(login)){
            if(admSenha.equals(senha)){
                System.out.println("Administrador padrão logado!");
                return new Usuario("Administrador padrão", admLogin, admSenha, true, PerfilAcesso.ADMINISTRADOR);
            } else {
                throw new AcessoNegadoException("Senha incorreta!");
            }
        }

        Usuario usuario = usuarioRepository.buscarPorLogin(login);

        if(usuario == null){
            throw new EntidadeNaoEncontradaException("Usuário não encontrado!");
        }

        if(!usuario.isAtivo()){
            throw new AcessoNegadoException("Usuário não está ativo!");
        }

        if(!usuario.getSenha().equals(senha)){
            throw new AcessoNegadoException("Senha incorreta!");
        }
        return usuario;
    }
}
