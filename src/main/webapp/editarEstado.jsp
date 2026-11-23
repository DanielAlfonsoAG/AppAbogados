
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
                                <h4>Editar Estado</h4>
                            </div>
                            <div class="card-body">
                                <% Casos cas = (Casos) request.getSession().getAttribute("casEditar");%>
                                <form action="svEditEstado" method="POST" enctype="multipart/form-data">
                                    <div class="row mb-3">
                                        <div class="col-md-9 mb-3 mb-md-0">
                                            <div class="form-floating">
                                                <textarea class="form-control" id="descripcion" name="descripcion" rows="5" cols="10" value="<%=cas.getDescripcion()%>" required></textarea>
                                                <label for="inputUser">Descripcion</label>
                                            </div>
                                        </div>
                                        <div class="col-md-3">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <input class="form-control" name = "archivos" id="archivos" type="file" value="<%=cas.getArchivos()%>" placeholder="Ingrese el archivo" required/>
                                                <label for="inputUser">archivos</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <select class="form-control" name="estado" value="<%=cas.getEstado()%>" required>
                                                    <option value="">--- Selecciona ---</option>
                                                    <option value="activo">Activo</option>
                                                    <option value="pendiente">Pendiente</option>
                                                    <option value="proceso">En Proceso</option>
                                                    <option value="cerrado">Cerrado</option>
                                                </select>
                                                <label for="inputUser">Estado</label>
                                            </div>
                                        </div>
                                    </div>        
                                    <div class="row mb-3">
                                        <div class="col-md-3">
                                            <div class="mt-4 md-0">
                                                <div class="d-grid">
                                                    <button class="btn btn-primary btn-block" type="submit">Editar Estado</button>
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

