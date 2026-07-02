package controller;

import exception.auth.AcessoNegadoException;
import exception.entity.comum.EditarEntidadeException;
import exception.entity.comum.EntidadeNaoEncontradaException;
import exception.business.ProcessoIlegalException;
import model.entity.Usuario;
import model.repository.UsuarioRepository;
import model.service.UsuarioService;
import java.util.List;

public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService = new UsuarioService();

    public UsuarioController(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public String Cadastrar(Usuario novoUsuario) {
        try {
            usuarioService.cadastrarUsuario(novoUsuario);

            return "Sucesso: Usuário " + novoUsuario.getLogin();

        } catch (AcessoNegadoException e) {
            return "Erro ao cadastrar: " + e.getMessage();
        }
    }

    public List<Usuario> ListarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    public Usuario BuscarPorId(int id) throws EntidadeNaoEncontradaException {
        try{
            return usuarioRepository.buscarPorId(id);

        }catch (EntidadeNaoEncontradaException e){
            throw new EntidadeNaoEncontradaException("ID não encontrado!");
        }
    }

    public Usuario BuscarPorLogin(String login) throws EntidadeNaoEncontradaException {
        try{
            return usuarioRepository.buscarPorLogin(login);

        } catch (EntidadeNaoEncontradaException e) {
            throw new EntidadeNaoEncontradaException("Login não encontrado");
        }
    }

    public Usuario EditarUsuario(String login, Usuario usuario){
        try{
            usuarioService.editarUsuario(login, usuario);
            return usuario;
        }catch (EditarEntidadeException e){
            System.out.println("Não encontrado " + e.getMessage());
            return null;
        }
    }

    public String InativarUsuario(Usuario usuario){
        try{
            usuarioService.inativarUsuario(usuario);

            return "Sucesso: O usuário com ID " + usuario + " foi inativado";
        }catch (ProcessoIlegalException e) {
            return "Erro ao inativar: " + e.getMessage();
        }
    }
}
