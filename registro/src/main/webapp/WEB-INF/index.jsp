<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registro</title>
</head>
<body>
	
			<div>
				<h2>Registrar</h2>
				<form:form action="/registro" method="POST" modelAttribute="nuevoUsuario" >
					<div>
						<form:label path="nombre" >Nombre:</form:label>
						<form:input path="nombre"/>
						<form:errors path="nombre" />
					</div>
					<div>
						<form:label path="apellido" >Apellido:</form:label>
						<form:input path="apellido" />
						<form:errors path="apellido" />
					</div>
					<div>
						<form:label path="email" >Email:</form:label>
						<form:input path="email" />
						<form:errors path="email" />
					</div>
					<div>
						<form:label path="password" >Password:</form:label>
						<form:password path="password" />
						<form:errors path="password" />
					</div>
					<div>
						<form:label path="confirmacion" >Confirmar Password:</form:label>
						<form:password path="confirmacion" />
						<form:errors path="confirmacion" />
					</div>
					<input type="submit" value="Registrarme" >
				</form:form>
			</div>
			<div class="col-6">
				<h2>Iniciar Sesión</h2>
				<form:form action="/login" method="POST" modelAttribute="loginUsuario" >
					<div>
						<form:label path="emailLogin" >E-mail:</form:label>
						<form:input path="emailLogin" />
						<form:errors path="emailLogin" />
					</div>
					<div>
						<form:label path="passwordLogin" >Password:</form:label>
						<form:password path="passwordLogin"  />
						<form:errors path="passwordLogin" />
					</div>
					<input type="submit" value="Iniciar Sesión" >
				</form:form>
			</div>
		
</body>
</html>