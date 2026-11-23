/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.valbuena;

import Logica.Abogado;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import Logica.Controladora;
import Logica.Usuario;

/**
 *
 * @author agude
 */
@WebServlet(name = "svEditAboga", urlPatterns = {"/svEditAboga"})
public class svEditAboga extends HttpServlet {

    Controladora control = new Controladora();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    int id = Integer.parseInt(request.getParameter("id"));
        Abogado abo = control.traerAbogado(id);
        HttpSession misession = request.getSession();
        misession.setAttribute("aboEditar", abo);
    response.sendRedirect("editarAbogado.jsp");
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);

        String dni = request.getParameter("dni");
        String nombre = request.getParameter("nombre");
        String apellidos = request.getParameter("apellidos");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        String especialidad = request.getParameter("especialidad");

        int idUsuario = Integer.parseInt(request.getParameter("usuario"));
        
        Usuario usuario = control.traerUsuario(idUsuario);
        
        Abogado abo = (Abogado) request.getSession().getAttribute("aboEditar");
        abo.setDni(dni);
        abo.setNombre(nombre);
        abo.setApellidos(apellidos);
        abo.setTelefono(telefono);
        abo.setDireccion(direccion);
        abo.setEspecialidad(especialidad);
        abo.setUnUsuario(usuario);
       
        control.editarAbogado(abo);
        response.sendRedirect("svAbogado");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
