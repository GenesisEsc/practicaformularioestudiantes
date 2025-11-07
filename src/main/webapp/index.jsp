<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1>Formulario Estudiantes</h1>
<br/>
<form action="formulario" method="POST">
    <div>
        <label>Ingrese el nombre</label>
        <input type="text" id="nombre" name="nombre">
    </div>
    <div>
        <label>Ingrese el apellido</label>
        <input type="text" id="apellido" name="apellido">
    </div>
    <div>
        <label>Numero de matricula</label>
        <input type="number" id="matricula" name="matricula">
    </div>
    <div>
        <label>Ingrese su carrera</label>
        <input type="text" id="carrera" name="carrera">
    </div>
    <div>
        <label>Ingrese su semestre</label>
        <input type="text" id="semestre" name="semestre">
    </div>
    <div>
        <input type="submit" value="enviar">
    </div>
</form>
</body>
</html>