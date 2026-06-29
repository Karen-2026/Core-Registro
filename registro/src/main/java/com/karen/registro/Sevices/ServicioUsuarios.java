package com.karen.registro.Sevices;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import com.karen.registro.Models.LoginUsuario;
import com.karen.registro.Models.Usuario;
import com.karen.registro.Repositories.RepositorioUsuarios;

@Service
public class ServicioUsuarios {
    @Autowired
	private RepositorioUsuarios repoUsuarios;
	
	
	public Usuario registrar(Usuario nuevoUsuario, BindingResult result) {
		
		String password = nuevoUsuario.getPassword();
		String confirmacion = nuevoUsuario.getConfirmacion();
		if(!password.equals(confirmacion)) {
			
			result.rejectValue("confirmacion", "Matches", "Passwords no coinciden"); 
		
		}
		
		
		String email = nuevoUsuario.getEmail();
		
		Usuario existeUsuario = repoUsuarios.findByEmail(email);
		if(existeUsuario != null) {
			
			result.rejectValue("email", "Unique", "El email ya está registrado en el sistema, elija otro");
		}
		
		
		if(result.hasErrors()) {
			return null;
		} else {
			
			String passwordHasheado = BCrypt.hashpw(password, BCrypt.gensalt());
			nuevoUsuario.setPassword(passwordHasheado);
			
			return repoUsuarios.save(nuevoUsuario);
		}
	}
	
	
	public Usuario login(LoginUsuario usuarioIniciandoSesion, BindingResult result) {
		
		String email = usuarioIniciandoSesion.getEmailLogin();
		Usuario existeUsuario = repoUsuarios.findByEmail(email); 
		if(existeUsuario == null) {
			
			result.rejectValue("emailLogin", "Unique", "E-mail no registrado");
		} else if(! BCrypt.checkpw(usuarioIniciandoSesion.getPasswordLogin(), existeUsuario.getPassword())) {
			
			result.rejectValue("passwordLogin", "Matches", "Password incorrecto");
		}
		
		if(result.hasErrors()) {
			return null;
		} else {
			return existeUsuario;
		}
	}
	
}
    

