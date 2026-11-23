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
@WebServlet(name = "svCaso", urlPatterns = {"/svCaso"})
@MultipartConfig
public class svCaso extends HttpServlet {
    
    Controladora control = new Controladora();
    
    private String[] extens = {".pdf",".docx"};
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Casos>listaCasos = new ArrayList<Casos>();
        listaCasos= control.getCasos();
        HttpSession misession = request.getSession();
        misession.setAttribute("listaCasos", listaCasos);
        response.sendRedirect("verCaso.jsp");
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
        String categoria_caso = request.getParameter("categoria_caso");
        String archivos = request.getParameter("archivos");
        Part part = request.getPart("archivos");
        String descripcion = request.getParameter("descripcion");
        String fecha = request.getParameter("fecha");
        String tipo_solicitud = request.getParameter("tipo_solicitud");
        String observaciones = request.getParameter("observaciones");
        String comentarios = request.getParameter("comentarios");
        String estado = request.getParameter("estado");
        
        
        int idAboga = Integer.parseInt(request.getParameter("abogado"));
        int idClien = Integer.parseInt(request.getParameter("cliente"));
        int idUsu = Integer.parseInt(request.getParameter("usuarios"));
        
        Abogado abogado = control.traerAbogado(idAboga);
        Cliente cliente = control.traerCliente(idClien);
        Usuario usu = control.traerUsuario(idUsu);
        String errorMessage = null;
        try {
            LocalDateTime fecha_ini = LocalDateTime.parse(fecha, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            LocalDateTime fecha_hoy = LocalDateTime.now();
            
            if (fecha_ini.isBefore(fecha_hoy)) {
                errorMessage = "La fecha y hora del caso no puede ser antes de la fecha actual.";
            }
        //generamos los mensajes de error de la fecha
        } catch (NumberFormatException  e) {
            errorMessage = "La fecha ingresada es inválida. Asegúrate de ingresar una fecha válida.";
        }
        //Enviamos el error al index
        if (errorMessage != null) {
            request.setAttribute("errorMessage", errorMessage);
            RequestDispatcher Respuesta_Error = request.getRequestDispatcher("altaCaso.jsp");
            Respuesta_Error.forward(request, response);
        }
        else{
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
            
            Casos cas = new Casos();
            cas.setFecha(fecha);
            cas.setTipo_solicitud(tipo_solicitud);
            cas.setCategoria_caso(categoria_caso);
            cas.setComentarios(comentarios);
            cas.setObservaciones(observaciones);
            cas.setDescripcion(descripcion);
            cas.setClien(cliente);
            cas.setAboga(abogado);
            cas.setUnUsuario(usu);
            cas.setArchivos("archivos/" + part.getSubmittedFileName());
            cas.setEstado(estado);
        control.crearCaso(cas);
        control.historialCasos(categoria_caso, fecha, tipo_solicitud, observaciones, comentarios, descripcion, abogado, cliente, usu);
        response.sendRedirect("svCaso");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
