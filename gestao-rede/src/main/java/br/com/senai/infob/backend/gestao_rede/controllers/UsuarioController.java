package br.com.senai.infob.backend.gestao_rede.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.senai.infob.backend.gestao_rede.models.Usuario;
import br.com.senai.infob.backend.gestao_rede.services.UsuarioService;

@RestController 
@RequestMapping ("/usuario")
public class UsuarioController {
    
    @Autowired 
    private UsuarioService usuarioService;

    @PostMapping ("/login")
    public String login(@RequestParam String email, @RequestParam String senha) {
        boolean logou = usuarioService.login(email, senha);
        if (logou) {
            return "Login feito com sucesso!";
        }
        return "Seu login falhou";
    }

    @GetMapping ("/contar")
    public long contar() {
        return usuarioService.contar();
    }

    @GetMapping ("/buscar-por-id/{id}")
    public Usuario buscarPorId(@PathVariable Integer id) {
        return usuarioService.buscarPorId(id);
    }

    @GetMapping ("/listar")
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    @PostMapping ("/cadastrar")
    public Usuario salvar(@RequestBody Usuario usuario) {
        return usuarioService.salvar(usuario);
    }

    @PutMapping ("/atualizar/{id}")
    public Usuario atualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        return usuarioService.atualizar(id, usuario);
    }

    @DeleteMapping ("/Remover/{id}")
    public String remover(@PathVariable Integer id) {
        return "Usuário deletado com sucesso!";
    }
}
