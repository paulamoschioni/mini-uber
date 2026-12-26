//codigo que pede ao Spring um codigo que ja existe
package com.paulamoschioni.miniuber;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByEmail(String email); 
}