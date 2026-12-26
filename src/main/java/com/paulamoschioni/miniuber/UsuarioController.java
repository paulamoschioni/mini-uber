package com.paulamoschioni.miniuber;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuarioController {
    private UsuarioRepository repository;
    private BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    public UsuarioController(UsuarioRepository r){
        repository = r;
    }

    @PostMapping("/usuarios")
    public String cadastrar(@RequestParam("nome") String n,
                            @RequestParam("email") String e,
                            @RequestParam("senha") String s){
        Usuario u = new Usuario();
        u.setNome(n);
        u.setEmail(e);
        u.setSenhaHash(bcrypt.encode(s));
        repository.save(u);
        return "Cadastro feito. Seu id: " + u.getId();
    }

    @PostMapping("/login")
    public String entrar(@RequestParam("email") String e,
                         @RequestParam("senha") String s){
        Usuario u = repository.findByEmail(e);
        if(u != null && bcrypt.matches(s, u.getSenhaHash())){
           return "Bem-vinda, " + u.getNome() + "!";
        }
        return "E-mail ou senha incorretos";
    }
}