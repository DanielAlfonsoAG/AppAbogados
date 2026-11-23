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
import Logica.Casos;
import Logica.Controladora;
import Logica.Abogado;
import Logica.Cliente;

/**
 *
 * @author agude
 */
@WebServlet(name = "svMicaso", urlPatterns = {"/svMicaso"})
public class svMicaso extends HttpServlet {
    
    Controladora control = new Controladora();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String usuario =request.getParameter("id");
        
        if (usuario!= null && !usuario.isEmpty()) {
            int idUsu = Integer.parseInt(usuario);
            List<Casos> listaCasos = control.miCaso(idUsu);
            HttpSession misession = request.getSession();
            misession.setAttribute("listaCasos", listaCasos);
            response.sendRedirect("verMiCaso.jsp");
        }
        else {
    // Manejar el caso donde el parámetro es nulo o vacío
    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "El parámetro idUsu es inválido o no proporcionado.");
}
        
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
