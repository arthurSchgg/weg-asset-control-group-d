package controller;

import exception.AcessoNegadoException;
import exception.EntidadeNaoEncontradaException;
import model.entity.Usuario;
import model.repository.UsuarioRepository;
import model.service.UsuarioService;

import java.util.HashMap;

public class UsuarioController {

    private UsuarioRepository usuarioRepository;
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

    public HashMap<Integer, Usuario> ListarUsuarios() throws EntidadeNaoEncontradaException {
        try{
            return usuarioService.listarUsuarios();
        }catch (EntidadeNaoEncontradaException e){
            throw new EntidadeNaoEncontradaException("Nenhum usuário encontrado");
        }
    }

    public Usuario BuscarPorId(Usuario usuario) throws EntidadeNaoEncontradaException {
        try{
            return usuarioService.buscarPorId(usuario.getId());

        }catch (EntidadeNaoEncontradaException e){
            throw new EntidadeNaoEncontradaException("ID não encontrado!");
        }
    }

    public Usuario BuscarPorLogin(Usuario usuario) throws EntidadeNaoEncontradaException {
        try{
            return usuarioService.buscarPorLogin(usuario.getLogin());

        } catch (EntidadeNaoEncontradaException e) {
            throw new EntidadeNaoEncontradaException("Login não encontrado");
        }
    }

    public Usuario EditarUsuario(int id, Usuario usuario){
        try{
            return usuarioService.editarUsuario(id, usuario);
        }catch (EntidadeNaoEncontradaException e){
            System.out.println("Não encontrado " + e.getMessage());
            return null;
        }
    }

    public String InativarUsuario(int id){
        try{
            return usuarioService.inativar(id);

            return "Sucesso: O usuário com ID " + id + " foi inativado";
        }catch (exception.EntidadeNaoEncontradaException e) {
            return "Erro ao inativar: " + e.getMessage();
        }
    }
}
