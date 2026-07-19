<%@page import="modelo.*"%>

<%

Alumno a = new Alumno();

a.setNombre(request.getParameter("nombre"));
a.setApellido(request.getParameter("apellido"));
a.setEdad(Integer.parseInt(request.getParameter("edad")));
a.setCorreo(request.getParameter("correo"));
a.setCarrera(request.getParameter("carrera"));

AlumnoDAO dao = new AlumnoDAO();

dao.agregar(a);

response.sendRedirect("index.jsp");

%>