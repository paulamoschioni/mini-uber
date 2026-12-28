package com.paulamoschioni.miniuber;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class UsuarioController {
    private UsuarioRepository repository;
    private BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

    public UsuarioController(UsuarioRepository r){
        repository = r;
    }

    @PostMapping("/usuarios")
    public String cadastrar(@RequestParam("nome") String n, @RequestParam("email") String e, @RequestParam("senha") String s){
        Usuario u = new Usuario();
        u.setNome(n);
        u.setEmail(e);
        u.setSenhaHash(bcrypt.encode(s));
        repository.save(u);
        return "Cadastro feito. Seu id: " + u.getId();
    }

    @PostMapping("/login")
    public RedirectView entrar(@RequestParam("email") String e, @RequestParam("senha") String s, HttpSession sessao){
        Usuario u = repository.findByEmail(e);
        if(u != null && bcrypt.matches(s, u.getSenhaHash())){
        sessao.setAttribute("idUsuario", u.getId());
        return new RedirectView("/inicio");
    }
    return new RedirectView("/login.html?erro");
    }

    @GetMapping("/eu")                                                // novo daqui para baixo
    public String quemSouEu(HttpSession sessao){
        Long id = (Long) sessao.getAttribute("idUsuario");

        if(id == null){
            return "Você ainda não entrou";
        }
        Usuario u = repository.findById(id).get();
        return "Você é " + u.getNome();
    }
}