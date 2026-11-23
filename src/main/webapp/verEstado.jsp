
<%@page import="Logica.Casos"%>
<%@page import="java.util.List"%>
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

                            </div>
                            <div class="card-body">
                                <table id="datatablesSimple">
                                    <thead>
                                        <tr>
                                            <th>Id</th>
                                            <th>Estado</th>
                                            <th>Descripcion</th>
                                            <th>Archivo</th>
                                            <th width="10%">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id</th>
                                            <th>Estado</th>
                                            <th>Descripcion</th>
                                            <th>Archivo</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </tfoot>
                                    <% Casos listaCasos = (Casos) request.getSession().getAttribute("verEstado");%>
                                    <tbody>
                                        <tr>
                                            <td><%=listaCasos.getId_casos()%></td>
                                            <td><%=listaCasos.getEstado()%></td>
                                            <td><%=listaCasos.getDescripcion()%></td>
                                            <td><a class="btn btn-outline-info btn-block" href="svDescarga?id=<%=listaCasos.getId_casos()%>">Descargar archivo <i class="fa fa-download" aria-hidden="true"></i></a></td>
                                            <td>
                                                <%
                                                String rol = (String) request.getSession().getAttribute("rol");
                                                if ("Admin".equals(rol) && "Auxiliar Administrativo".equals(rol) && "Abogado".equals(rol)) {
                                                   %>
                                                <form name="editar" action="svEditEstado" method="GET">
                                                    <button class="btn btn-outline-info btn-block" title="Editar Registro">
                                                        <i class="fa fa-pencil" aria-hidden="true"></i>
                                                    </button>
                                                    <input type="Hidden" name="id" value="<%=listaCasos.getId_casos()%>">
                                                </form>
                                                <%
                                                    }
                                                   %>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table> 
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

