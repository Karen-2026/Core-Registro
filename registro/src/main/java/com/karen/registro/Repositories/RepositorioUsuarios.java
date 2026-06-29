package com.karen.registro.Repositories;



import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.karen.registro.Models.Usuario;

@Repository
public interface RepositorioUsuarios extends JpaRepository<Usuario, Long> {
	
	Usuario findByEmail(String email); 
	
}
