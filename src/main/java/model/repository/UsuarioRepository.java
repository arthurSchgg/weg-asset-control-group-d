package model.repository;

import model.anotations.Identificador;
import model.anotations.VerificarNegativos;

import exception.entity.comum.EntidadeNaoEncontradaException;

import model.entity.Usuario;
import model.enums.PerfilAcesso;

import java.util.HashMap;

public class UsuarioRepository {

    static int geradorID = 0;

    private HashMap<Integer, Usuario> usuarios;

    public UsuarioRepository(){
        this.usuarios = new HashMap<Integer, Usuario>();
    }

    public void salvar(Usuario usuario){
        usuarios.put(geradorID, usuario);
        usuario.setId(geradorID++);
    }

    public void atualizar(@Identificador int id,
                          String nome,
                          String login,
                          String senha,
                          PerfilAcesso perfilAcesso,
                          boolean ativo) throws EntidadeNaoEncontradaException {

        Usuario usuario = null;
        try {
            usuario = buscarPorId(id);
        } catch (EntidadeNaoEncontradaException e) {
            throw new EntidadeNaoEncontradaException("Erro ao buscar por ID.");
        }

        if (nome != null) usuario.setNome(nome);
        if (login != null) usuario.setLogin(login);
        if (senha != null) usuario.setSenha(senha);
        if (perfilAcesso != null) usuario.setPerfilAcesso(perfilAcesso);
        //if (ativo != null) usuario.setAtivo(ativo);

    }
    public void atualizar(@Identificador String login,
                          String nome,
                          String senha,
                          PerfilAcesso perfilAcesso,
                          boolean ativo) throws EntidadeNaoEncontradaException {

        Usuario usuario = null;
        try {
            usuario = buscarPorLogin(login);
        } catch (EntidadeNaoEncontradaException e) {
            throw new EntidadeNaoEncontradaException("Erro ao buscar por Login.");
        }
        if (nome != null) usuario.setNome(nome);
        if (senha != null) usuario.setSenha(senha);
        if (perfilAcesso != null) usuario.setPerfilAcesso(perfilAcesso);
        //if (ativo != null) usuario.setAtivo(ativo);

     }

    @VerificarNegativos
    public Usuario buscarPorId(int id) throws EntidadeNaoEncontradaException{
        Usuario out = usuarios.get(id);
        if (out != null) { return out; }
        throw new EntidadeNaoEncontradaException("Usuário não encontrado.");
    }

    public Usuario buscarPorLogin(String login) throws EntidadeNaoEncontradaException{
        Usuario out = null;
        for(Usuario u : usuarios.values()){
            if (u.getLogin().equals(login)) out = u;
        }
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Usuário não encontrado.");
    }

    public HashMap<Integer, Usuario> listarTodos(){
        return usuarios;
    }

    public HashMap<Integer, Usuario> listarUsuariosAtivos(){
        HashMap<Integer, Usuario> usuariosAtivos = new HashMap<>();
        for (Usuario u : usuarios.values()) {
            if (u.isAtivo()) {
                usuariosAtivos.put(u.getId(), u);
            }
        }
        return usuariosAtivos;
    }

    @VerificarNegativos
    public void inativar(@Identificador int id) throws EntidadeNaoEncontradaException {
        Usuario usuario = buscarPorId(id);
        usuario.setAtivo(false);
    }

}
