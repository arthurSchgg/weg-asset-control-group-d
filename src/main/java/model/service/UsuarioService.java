package model.service;

import exception.auth.AutenticacaoException;
import exception.auth.usuario.LoginInvalidoException;
import exception.auth.usuario.PerfilInvalidoException;
import exception.auth.usuario.SenhaInvalidaException;
import exception.auth.usuario.UsuarioInvalidoException;
import exception.business.ProcessoIlegalException;
import exception.entity.comum.EntidadeNaoEncontradaException;
import exception.entity.comum.NomeInvalidoExpection;
import exception.entity.comum.EditarEntidadeException;
import model.entity.Usuario;
import model.enums.PerfilAcesso;
import model.repository.UsuarioRepository;
import model.anotations.*;

import java.util.List;
import java.util.stream.Collectors;

public class UsuarioService {

    private final UsuarioRepository usuarios;

    public UsuarioService(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    public void cadastrarUsuario(String nome, String login, String senha, boolean ativo, PerfilAcesso perfilStr) {

        Usuario usuario = new Usuario(nome, login, senha, ativo, perfilStr);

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
                    modelo.isAtivo());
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

    public Usuario buscarPorId(int id) throws EntidadeNaoEncontradaException {
        return usuarios.buscarPorId(id);
    }

    public Usuario buscarPorLogin(String login) throws EntidadeNaoEncontradaException {
        return usuarios.buscarPorLogin(login);
    }

    public void inativarUsuario(Usuario usuario) throws ProcessoIlegalException {

        boolean temADM = false;

        for (Usuario u : listarUsuarios()){
            if(u.getPerfilAcesso() == PerfilAcesso.ADMINISTRADOR && u.isAtivo() && !u.getLogin().equals(usuario.getLogin())) {
                temADM = true;
                break;
            }
        }

        if(usuario.getPerfilAcesso() == PerfilAcesso.ADMINISTRADOR && !temADM){
            throw new ProcessoIlegalException("Não é possível inativar o único Administrador Ativo do Sistema");
        }

        usuario.setAtivo(false);

    }

    private void validarUsuario(Usuario usuario) throws UsuarioInvalidoException {

        try {
            validarLogin(usuario.getLogin());
            validarNome(usuario.getNome());
            validarSenha(usuario.getSenha());
            validarPerfil(usuario.getPerfilAcesso());
        } catch (RuntimeException e) {
            throw new UsuarioInvalidoException(e.getMessage());
        }
    }

    private void validarLogin(@NotNull @Unique String login) throws LoginInvalidoException {
        if (login == null || login.isBlank()) throw new LoginInvalidoException("campo Login vazio.");

        for (Usuario u : usuarios.listarTodos().values()) {
            if (u.getLogin().equals(login)) throw new LoginInvalidoException("este Login já existe.");
        }
    }

    private void validarSenha(@NotNull String senha) throws SenhaInvalidaException {
        if (senha == null || senha.isBlank()) throw new SenhaInvalidaException("campo Senha vazio.");
    }

    private void validarNome(@NotNull String nome) throws NomeInvalidoExpection {
        if (nome == null || nome.isBlank()) throw new NomeInvalidoExpection("campo Nome vazio.");
    }

    private void validarPerfil(@NotNull PerfilAcesso perfil) throws PerfilInvalidoException {
        if (perfil == null) throw new PerfilInvalidoException("campo Perfil vazio.");
    }

}
