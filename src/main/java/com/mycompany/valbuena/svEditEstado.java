/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.valbuena;

import Logica.Abogado;
import Logica.Casos;
import Logica.Cliente;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import Logica.Controladora;
import Logica.Datos;
import Logica.Usuario;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.servlet.RequestDispatcher;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.Part;

/**
 *
 * @author agude
 */
@MultipartConfig
@WebServlet(name = "svEditEstado", urlPatterns = {"/svEditEstado"})
public class svEditEstado extends HttpServlet {

    Controladora control = new Controladora();
    private String[] extens = {".pdf",".docx"};
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    int id = Integer.parseInt(request.getParameter("id"));
        Casos cas = control.traerCasos(id);
        HttpSession misession = request.getSession();
        misession.setAttribute("casEditar", cas);
    response.sendRedirect("editarEstado.jsp");
    }
    
    private String saveFile(Part part, File pathUploads){
    String pathAbsolute="";
        try {
            Path path = Paths.get(part.getSubmittedFileName());
            String filename = path.getFileName().toString();
            InputStream input = part.getInputStream();
            if (input != null) {
                File file = new File(pathUploads,filename);
                pathAbsolute = file.getPath();
                
                Files.copy(input, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pathAbsolute;
    }
    private boolean isExtension(String fileName, String[] extensions){
        for (String et: extensions) {
            if (fileName.toLowerCase().endsWith(et)) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);

        String archivos = request.getParameter("archivos");
        Part part = request.getPart("archivos");
        String descripcion = request.getParameter("descripcion");
        String estado = request.getParameter("estado");
        
        
            if (part == null) {
                System.out.println("No ha seleccionado un archivo");
                return;
            }
            
            if (isExtension(part.getSubmittedFileName(), extens)) {
                Datos datos = new Datos();
                datos= control.traerDatos(1);
                String pathFiles= datos.getRuta();
                File uploads = new File(pathFiles);
                
                String archivo = saveFile(part, uploads);
            }
        Casos cas = (Casos) request.getSession().getAttribute("casEditar");
        
            cas.setEstado(estado);
            cas.setDescripcion(descripcion);
            cas.setArchivos("archivos/" + part.getSubmittedFileName());
       
        control.editarCasos(cas);
        response.sendRedirect("svCaso");
        
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
