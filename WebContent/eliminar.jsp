<%@page import="modelo.*"%>

<%

int id = Integer.parseInt(request.getParameter("id"));

AlumnoDAO dao = new AlumnoDAO();

dao.eliminar(id);

response.sendRedirect("index.jsp");

%>