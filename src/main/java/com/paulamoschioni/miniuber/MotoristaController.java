package com.paulamoschioni.miniuber;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class MotoristaController {
    private MotoristaRepository repository;

    public MotoristaController(MotoristaRepository r){
        repository = r;
    }

    @PostMapping("/motoristas")
    public String virarMotorista(@RequestParam("placa") String p,
                                 HttpSession sessao){
        Long id = (Long) sessao.getAttribute("idUsuario");

        if(id == null){
            return "Você ainda não entrou";
        }

        Motorista m = new Motorista();
        m.setId(id);
        m.setPlacaCarro(p);
        repository.save(m);

        return "Agora você é motorista! Placa: " + m.getPlacaCarro();
    }

    @GetMapping("/inicio")
    public RedirectView inicio(HttpSession sessao){
        Long id = (Long) sessao.getAttribute("idUsuario");

        if(id == null){
            return new RedirectView("/login.html");
        }

        if(repository.existsById(id)){
            return new RedirectView("/motorista.html");
        }

        return new RedirectView("/passageiro.html");
    }
}
