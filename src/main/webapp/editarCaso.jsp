
<%@page import="Logica.Casos"%>
<%@page import="Logica.Abogado"%>
<%@page import="Logica.Cliente"%>
<%@page import="Logica.Controladora"%>
<%@page import="Logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
    <jsp:include page="layout/header.jsp"/>
    <body class="sb-nav-fixed">

        <%@include file="layout/validarSesion.jsp"%>
        <jsp:include page="layout/NavegacionHorizontal.jsp"/>   
        <div id="layoutSidenav">
            <div id="layoutSidenav_nav">
                <jsp:include page="layout/NavegacionVertical.jsp"/>  
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="container-fluid px-4">
                        <h1 class="mt-4">Valbuena Abogados</h1>
                        <div class="card mb-4">
                            <div class="card-header">
                                <h4>Editar Casos</h4>
                            </div>
                            <div class="card-body">
                                <% Casos cas = (Casos) request.getSession().getAttribute("casEditar");%>
                                <form action="svEditCaso" method="POST" enctype="multipart/form-data">
                                    <div class="row mb-3">
                                        <div class="col-md-4 mb-3 mb-md-0">
                                            <div class="form-floating">
                                                <select class="form-control" id="categoria_caso" name="categoria_caso" value="<%=cas.getCategoria_caso()%>" required>
                                                    <option value="">--- Selecciona ---</option>
                                                    <option value="derecho civil">derecho civil</option>
                                                    <option value="derecho laboral">derecho laboral</option>
                                                    <option value="derecho penal">derecho penal</option>
                                                    <option value="derecho Administrativo">derecho Administrativo</option>
                                                </select>
                                                <label for="inputUser">Categoria del caso</label>
                                            </div>
                                        </div>
                                        <div class="col-md-3">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <input class="form-control" name = "archivos" id="archivos" type="file" value="<%=cas.getArchivos()%>" placeholder="Ingrese el archivo" required/>
                                                <label for="inputUser">archivos</label>
                                            </div>
                                        </div>
                                        <input type="Hidden" name="estado" value="activo">
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-3">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <input class="form-control" name = "fecha" id="fecha" type="datetime-local" placeholder="Ingrese la Fecha" value="<%=cas.getFecha()%>" required/>
                                                <label for="inputUser">Fecha y Hora del caso</label>
                                            </div>
                                        </div>
                                        <div class="col-md-9">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <textarea class="form-control" id="descripcion" name="descripcion" rows="5" cols="10" value="<%=cas.getDescripcion()%>" required></textarea>
                                                <label for="inputUser">Descripcion</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <select class="form-control" id="tipo_solicitud" name="tipo_solicitud" value="<%=cas.getTipo_solicitud()%>" required>
                                                    <option value="">--- Selecciona ---</option>
                                                    <option value="civil">civil</option>
                                                    <option value="penal">penal</option>
                                                    <option value="laboral">laboral</option>
                                                    <option value="comercial">comercial</option>
                                                </select>
                                                <label for="inputUser">tipo de solicitud</label>
                                            </div>
                                        </div>
                                        <div class="col-md-6">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <textarea class="form-control" id="comentarios" name="comentarios" rows="5" cols="10" value="<%=cas.getComentarios()%>" required></textarea>
                                                <label for="inputUser">Comentarios</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-12">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <textarea class="form-control" id="observaciones" name="observaciones" rows="5" cols="10" value="<%=cas.getObservaciones()%>" required></textarea>
                                                <label for="inputUser">Observaciones</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-4">
                                            <div class="form-floating">
                                                <%  
                                                    Controladora control = new Controladora();
                                                    List<Cliente> listaClientes = new ArrayList<Cliente>();
                                                    listaClientes = control.getClientes();
                                                %>    
                                                <select class="form-control" id="cliente" name="cliente" value="<%=cas.getClien()%>" required>
                                                    <option></option>
                                                    <%
                                                        for (Cliente cli : listaClientes) {
                                                    %>
                                                    <option value="<%=cli.getId()%>"><%=cli.getNombre()%></option>
                                                    <%
                                                        }
                                                    %>
                                                </select>
                                                <label for="inputUser">Cliente</label>
                                            </div>
                                        </div>
                                        <div class="col-md-4">
                                            <div class="form-floating">
                                                <%
                                                    List<Abogado> listaAbogados = new ArrayList<Abogado>();
                                                    listaAbogados = control.getAbogado();
                                                %>    
                                                <select class="form-control" id="abogado" name="abogado" value="<%=cas.getAboga()%>" required>
                                                    <option></option>
                                                    <%
                                                        for (Abogado abo : listaAbogados) {
                                                    %>
                                                    <option value="<%=abo.getId()%>"><%=abo.getNombre()%></option>
                                                    <%
                                                        }
                                                    %>
                                                </select>
                                                <label for="inputUser">Abogados</label>
                                            </div>
                                        </div>
                                        <div class="col-md-4">
                                            <div class="form-floating">
                                                <%
                                                    List<Usuario> listaUsuarios = new ArrayList<Usuario>();
                                                    listaUsuarios = control.getUsuario();
                                                %>    
                                                <select class="form-control" id="usuarios" name="usuarios" value="<%=cas.getUnUsuario()%>" required>
                                                    <option></option>
                                                    <%
                                                        for (Usuario usu : listaUsuarios) {
                                                    %>
                                                    <option value="<%=usu.getId_usuario()%>"><%=usu.getUsuarios()%></option>
                                                    <%
                                                        }
                                                    %>
                                                </select>
                                                <label for="inputUser">Usuarios</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-12">
                                            <div class="form-floating">
                                                <% 
                                                    String errorMessage = (String) request.getAttribute("errorMessage");
                                                    if (errorMessage != null) {
                                                %>

                                                <div style="color: red; font-weight: bold;">
                                                    <%=errorMessage%>
                                                </div>
                                                <%
                                                    }
                                                %>
                                            </div>
                                        </div>
                                    </div>            
                                    <div class="row mb-3">
                                        <div class="col-md-3">
                                            <div class="mt-4 md-0">
                                                <div class="d-grid">
                                                    <button class="btn btn-primary btn-block" type="submit">Editar Caso</button>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="col-md-3">
                                            <div class="mt-4 md-0">
                                                <div class="d-grid">
                                                    <a class="btn btn-danger btn-block" href="svCaso">Cancelar</a>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </form>
                            </div>
                        </div>
                    </div>
                </main>
                <jsp:include page="layout/footer.jsp"/>
            </div>
        </div>
        <jsp:include page="layout/scripts.jsp"/>
    </body>
</html>

