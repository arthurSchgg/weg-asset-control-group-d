package model.service;

import exception.*;
import model.entity.Usuario;
import model.enums.PerfilAcesso;
import model.repository.UsuarioRepository;
import model.anotations.*;

import java.lang.annotation.Inherited;
import java.util.List;
import java.util.stream.Collectors;

public class UsuarioService {

    UsuarioRepository usuarios = new UsuarioRepository();

    public void cadastrarUsuario(Usuario usuario) {

        try {
            validarUsuario(usuario);
        } catch (UsuarioInvalidoException e) {
            throw new AutenticacaoException();
        }
        usuarios.salvar(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarios.listarTodos().values().stream().collect(Collectors.toUnmodifiableList());
    }

    public void editarUsuario(@Identificador int id, Usuario modelo) {

        try {
            usuarios.atualizar(id,
                    modelo.getNome(),
                    modelo.getLogin(),
                    modelo.getSenha(),
                    modelo.getPerfilAcesso(),
                    false/*modelo.isAtivo()*/);
        }catch (EntidadeNaoEncontradaException e){
            throw new EditarEntidadeException("Usuario");
        }
    }
    public void editarUsuario(@Identificador String login, Usuario modelo) {

        try {
            usuarios.atualizar(login,
                    modelo.getNome(),
                    modelo.getSenha(),
                    modelo.getPerfilAcesso(),
                    false/*modelo.isAtivo()*/);
        }catch (EntidadeNaoEncontradaException e){
            throw new EditarEntidadeException("Usuario");
        }
    }

    public void inativarUsuario(Usuario usuario){



    }

    public void validarUsuario(Usuario usuario) throws UsuarioInvalidoException {

        try {
            validarLogin(usuario.getLogin());
            validarNome(usuario.getNome());
            validarSenha(usuario.getSenha());
            validarPerfil(usuario.getPerfilAcesso());
        } catch (RuntimeException e) {
            throw new UsuarioInvalidoException(e.getMessage());
        }
    }

    public void validarLogin(@NotNull @Unique String login) throws LoginInvalidoException {
        if (login == null || login.isBlank()) throw new LoginInvalidoException("campo Login vazio.");

        for (Usuario u : usuarios.listarTodos().values()) {
            if (u.getLogin().equals(login)) throw new LoginInvalidoException("este Login já existe.");
        }
    }

    public void validarSenha(@NotNull String senha) throws SenhaInvalidaException {
        if (senha == null || senha.isBlank()) throw new SenhaInvalidaException("campo Senha vazio.");
    }

    public void validarNome(@NotNull String nome) throws NomeInvalidoExpection {
        if (nome == null || nome.isBlank()) throw new NomeInvalidoExpection("campo Nome vazio.");
    }

    public void validarPerfil(@NotNull PerfilAcesso perfil) throws PerfilInvalidoException {
        if (perfil == null) throw new PerfilInvalidoException("campo Perfil vazio.");
    }

}
