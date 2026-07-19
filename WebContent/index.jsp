<%@page import="java.util.*"%>
<%@page import="modelo.AlumnoDAO"%>
<%@page import="modelo.Alumno"%>

<html>
<head>
<title>CRUD JSP MYSQL</title>
</head>

<body>

<h2>Registrar Alumno</h2>

<form action="guardar.jsp">

Nombre:
<input type="text" name="nombre"><br><br>

Apellido:
<input type="text" name="apellido"><br><br>

Edad:
<input type="number" name="edad"><br><br>

Correo:
<input type="text" name="correo"><br><br>

Carrera:
<input type="text" name="carrera"><br><br>

<input type="submit" value="Guardar">

</form>

<hr>

<h2>Lista de alumnos</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Nombre</th>
<th>Apellido</th>
<th>Edad</th>
<th>Correo</th>
<th>Carrera</th>
<th>Eliminar</th>
</tr>

<%
AlumnoDAO dao = new AlumnoDAO();
List<Alumno> lista = dao.listar();

for(Alumno a : lista){
%>

<tr>

<td><%=a.getId()%></td>
<td><%=a.getNombre()%></td>
<td><%=a.getApellido()%></td>
<td><%=a.getEdad()%></td>
<td><%=a.getCorreo()%></td>
<td><%=a.getCarrera()%></td>

<td>
<a href="eliminar.jsp?id=<%=a.getId()%>">
Eliminar
</a>
</td>

</tr>

<%
}
%>

</table>

</body>
</html>