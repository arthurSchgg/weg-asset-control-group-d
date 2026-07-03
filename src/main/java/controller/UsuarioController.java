package controller;

import exception.auth.AcessoNegadoException;
import exception.entity.comum.EditarEntidadeException;
import exception.entity.comum.EntidadeNaoEncontradaException;
import model.entity.Usuario;
import model.enums.PerfilAcesso;
import model.service.UsuarioService;
import java.util.List;

public class UsuarioController {

    private final UsuarioService usuarioService;

    // Construtor limpo: recebe apenas o Service
    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    public String Cadastrar(String nome, String login, String senha, boolean ativo, PerfilAcesso perfilStr) {
        try {
            usuarioService.cadastrarUsuario(nome, login, senha, ativo, perfilStr);
            return "Sucesso: Usuário " + login + " cadastrado com sucesso.";
        } catch (AcessoNegadoException e) {
            return "Erro ao cadastrar: " + e.getMessage();
        }
    }

    public List<Usuario> ListarUsuarios() {
        return usuarioService.listarUsuarios();
    }

    public Usuario BuscarPorId(int id) throws EntidadeNaoEncontradaException {
        try{
            // Alterado para chamar o service
            return usuarioService.buscarPorId(id);
        }catch (EntidadeNaoEncontradaException e){
            throw new EntidadeNaoEncontradaException("ID não encontrado!");
        }
    }

    public Usuario BuscarPorLogin(String login) throws EntidadeNaoEncontradaException {
        try{
            // Alterado para chamar o service
            return usuarioService.buscarPorLogin(login);
        } catch (EntidadeNaoEncontradaException e) {
            throw new EntidadeNaoEncontradaException("Login não encontrado");
        }
    }

    public String InativarUsuario(Usuario usuario){
        try{
            usuarioService.inativarUsuario(usuario);
            return "Sucesso: O usuário " + usuario.getLogin() + " foi inativado";
        }catch (Exception e){
            return "Erro ao inativar: " + e.getMessage();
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

}
