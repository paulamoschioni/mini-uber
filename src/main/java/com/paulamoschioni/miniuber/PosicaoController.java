package com.paulamoschioni.miniuber;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PosicaoController {
    private PosicaoRepository repository;

    public PosicaoController(PosicaoRepository r){
        repository = r;
    }

    @PostMapping("/posicoes")
    public void receber(@RequestParam("id") Long id, @RequestParam("lat") double lat, @RequestParam("lon") double lon){
        repository.salvar(id, lat, lon);              
    }

    @GetMapping("/posicoes/{id}")
    public String consultar(@PathVariable("id") Long id){
        String posicao = repository.buscar(id);

        if(posicao == null){
            return "Motorista sem posição recente";
        }
        return posicao;
    }
}