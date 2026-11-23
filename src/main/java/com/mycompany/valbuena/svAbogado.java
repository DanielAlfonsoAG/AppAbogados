/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.valbuena;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import Logica.Controladora;
import Logica.Abogado;
import Logica.Casos;

import Logica.Usuario;

/**
 *
 * @author agude
 */
@WebServlet(name = "svAbogado", urlPatterns = {"/svAbogado"})
public class svAbogado extends HttpServlet {

    Controladora control = new Controladora();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    List<Abogado>listaAbogados = new ArrayList<Abogado>();
        listaAbogados= control.getAbogado();
        HttpSession misession = request.getSession();
        misession.setAttribute("listaAbogados", listaAbogados);
        response.sendRedirect("verAbogado.jsp");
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
                       
        control.crearAbogado(dni, nombre, apellidos, telefono, direccion, especialidad, usuario);
        
        response.sendRedirect("svAbogado");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
