package com.paulamoschioni.miniuber;

public interface PosicaoRepository {
    void salvar(Long id, double lat, double lon);
    String buscar(Long id);
}