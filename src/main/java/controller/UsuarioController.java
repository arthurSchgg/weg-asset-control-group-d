package controller;

import model.repository.UsuarioRepository;
import model.service.UsuarioService;

public class UsuarioController {

    private UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService = new UsuarioService();

    public UsuarioController(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }
}
