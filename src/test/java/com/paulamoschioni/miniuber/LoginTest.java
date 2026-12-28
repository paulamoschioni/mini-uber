package com.paulamoschioni.miniuber;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.view.RedirectView;

import com.paulamoschioni.miniuber.UsuarioController;

@SpringBootTest
@Transactional
class LoginTest {
    @Autowired
    private UsuarioController controller;

    @Test
    void senhaErradaNaoEntra(){
        controller.cadastrar("Ana", "ana@teste.com", "gato123");
        MockHttpSession sessao = new MockHttpSession();

        RedirectView r = controller.entrar("ana@teste.com", "errada", sessao);

        assertEquals("/login.html?erro", r.getUrl());
        assertNull(sessao.getAttribute("idUsuario"));
    }

    @Test
    void senhaCertaEntra(){
        controller.cadastrar("Ana", "ana@teste.com", "gato123");
        MockHttpSession sessao = new MockHttpSession();

        RedirectView r = controller.entrar("ana@teste.com", "gato123", sessao);

        assertEquals("/inicio", r.getUrl());
        assertNotNull(sessao.getAttribute("idUsuario"));
    }
}