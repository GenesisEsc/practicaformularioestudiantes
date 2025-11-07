package org.example.practicaformularioestudiantes;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/formulario")
public class Servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        Integer matricula = Integer.parseInt(req.getParameter("matricula"));
        String carrera = req.getParameter("carrera");
        String semestre = req.getParameter("semestre");

        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Formulario</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>Datos del estudiante</h1>");
        out.println("<p>Nombre: "+nombre+"</p>");
        out.println("<p>Apellido: "+apellido+"</p>");
        out.println("<p>Matricula: "+matricula+"</p>");
        out.println("<p>Carrera: "+carrera+"</p>");
        out.println("<p>Semestre: "+semestre+"</p>");
        out.println("</body>");
        out.println("</html>");

    }
}
