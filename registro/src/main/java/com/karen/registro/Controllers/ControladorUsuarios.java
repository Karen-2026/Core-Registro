package com.karen.registro.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.karen.registro.Models.LoginUsuario;
import com.karen.registro.Models.Usuario;
import com.karen.registro.Sevices.ServicioUsuarios;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {
    @Autowired
	private ServicioUsuarios su;
	
	@GetMapping("/")
	public String index(@ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
						@ModelAttribute("loginUsuario") LoginUsuario loginUsuario) {
		
		return "index.jsp";
		
	}
	
	
	@PostMapping("/registro")
	public String registro(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario,
						   BindingResult result,
						   Model model,
						   HttpSession session) {
		
		su.registrar(nuevoUsuario, result);
		
		if(result.hasErrors()) {
			model.addAttribute("loginUsuario", new LoginUsuario()); 
			return "index.jsp";
		} else {
			
			session.setAttribute("usuarioEnSesion", nuevoUsuario); 
			return "redirect:/dashboard";
		}
		
		
	}
	
	
	@GetMapping("/dashboard")
	public String dashboard(HttpSession session) {
		if(session.getAttribute("usuarioEnSesion") == null) {
			return "redirect:/"; 
		}
		
		return "dashboard.jsp";
	}
	
	
	@PostMapping("/login")
	public String login(@Valid @ModelAttribute("loginUsuario") LoginUsuario loginUsuario,
						BindingResult result,
						Model model,
						HttpSession session) {
		
		Usuario usuarioIntentandoLogin = su.login(loginUsuario, result);
		if(result.hasErrors()) {
			model.addAttribute("nuevoUsuario", new Usuario());
			return "index.jsp";
		} else {
			session.setAttribute("usuarioEnSesion", usuarioIntentandoLogin); 
			return "redirect:/dashboard";
		}
		
	}
	
	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.removeAttribute("usuarioEnSesion"); 
		session.invalidate(); 
		return "redirect:/";
	}
	
	
}

