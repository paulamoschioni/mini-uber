package com.paulamoschioni.miniuber;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PosicaoController {
    private PosicaoRepository repository;
    private String chave;

    public PosicaoController(PosicaoRepository r, @Value("${SIMULADOR_CHAVE:}") String c){
        repository = r;
        chave = c;
    }

    @PostMapping("/posicoes")
    public void receber(@RequestHeader(value = "X-Chave", required = false) String recebida,
                        @RequestParam("id") Long id,
                        @RequestParam("lat") double lat,
                        @RequestParam("lon") double lon){
        if(chave.isEmpty() || !chave.equals(recebida)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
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