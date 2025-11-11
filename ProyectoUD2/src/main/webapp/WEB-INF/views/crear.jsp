<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
         pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <title>Crear Empleado</title>
</head>
<body>
<h1>Crear Empleado</h1>
<form action="empleado" method="post">
    <input type="hidden" name="opcion" value="guardar">
    <table border="1">
        <tr>
            <td>Nombre:</td>
            <td><input type="text" name="NOMBRE" size="50"></td>
        </tr>
        <tr>
            <td>DNI:</td>
            <td><input type="text" name="DNI" size="50"></td>
        </tr>
        <tr>
            <td>SEXO:</td>
            <td><input type="text" name="SEXO" size="50"></td>
        </tr>
        <tr>
            <td>CATEGORIA:</td>
            <td><input type="text" name="CATEGORIA" size="50"></td>
        </tr>
        <tr>
            <td>AÑOS:</td>
            <td><input type="text" name="AÑOS" size="50"></td>
        </tr>
    </table>
    <input type="submit" value="Guardar">
</form>
</body>
</html>