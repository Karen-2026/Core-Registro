package com.karen.registro.Models;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table
public class Usuario {
    @Id //PK
    @GeneratedValue(strategy=GenerationType.IDENTITY) //AI
	private Long id;
	
	@NotBlank(message="Ingresa tu nombre")
	@Size(min=3, max=100, message="El nombre debe tener al menos 3 caracteres")
	private String nombre;
	
	@NotBlank(message="Ingresa tu apellido")
	@Size(min=3, max=100, message="El apellido debe tener al menos 3 caracteres")
	private String apellido;
	
	@NotBlank(message="Ingresa tu email")
	@Email(message="Ingresa un email válido") 
	private String email;
	
	@NotBlank(message="Ingresa tu password")
	@Size(min=8, message="Password debe tener al menos 8 caracteres")
	@Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$", message = "Password necesita incluir al menos una letra mayúscula, una letra minúscula y un número")
	private String password;
	
	@Transient 
	private String confirmacion;
	
	@Column(updatable=false)
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date createdAt;
	
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private Date updatedAt;
	
	public Usuario() {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfirmacion() {
		return confirmacion;
	}

	public void setConfirmacion(String confirmacion) {
		this.confirmacion = confirmacion;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public Date getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Date updatedAt) {
		this.updatedAt = updatedAt;
	}
	

	@PrePersist
	protected void onCreate() {
       this.createdAt = new Date(); 
       this.updatedAt = this.createdAt;
	}
	
	
	@PreUpdate
	protected void onUpdate() {
       this.updatedAt = new Date(); 
	}

}

