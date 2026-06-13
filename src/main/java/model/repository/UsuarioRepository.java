package model.repository;

import model.anotations.Identificador;
import model.anotations.VerificarNegativos;

import exception.EntidadeNaoEncontradaException;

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
                          PerfilAcesso perfilAcesso){

        Usuario usuario = buscarPorId(id);

        if (nome != null) usuario.setNome(nome);
        if (login != null) usuario.setLogin(login);
        if (senha != null) usuario.setSenha(senha);
        if (perfilAcesso != null) usuario.setPerfilAcesso(perfilAcesso);

    }
    public void atualizar(@Identificador String login,
                          String nome,
                          String senha,
                          PerfilAcesso perfilAcesso){

        Usuario usuario = buscarPorLogin(login);

        if (nome != null) usuario.setNome(nome);
        if (senha != null) usuario.setSenha(senha);
        if (perfilAcesso != null) usuario.setPerfilAcesso(perfilAcesso);

    }


    @VerificarNegativos
    public Usuario buscarPorId(int id) throws EntidadeNaoEncontradaException{
        Usuario out = null;
        for (Usuario u : usuarios.values()){
            if (u.getId() == id) out = u;
        }
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Usuário não encontrado.");
    }

    public Usuario buscarPorLogin(String login) throws EntidadeNaoEncontradaException{
        Usuario out = null;
        for(Usuario u : usuarios.values()){
            if (u.getLogin().equals(login)) out = u;
        }
        if (out != null) return out;
        throw new EntidadeNaoEncontradaException("Usuário não econtrado.");
    }

    public HashMap<Integer, Usuario> listarTodos(){
        return usuarios;
    }



}
