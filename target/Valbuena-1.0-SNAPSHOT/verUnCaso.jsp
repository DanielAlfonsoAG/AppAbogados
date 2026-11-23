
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
                                            <th>Categoria</th>
                                            <th>Descripcion</th>
                                            <th>Fecha y Hora</th>
                                            <th>Tipo de solicitud</th>
                                            <th>Observaciones</th>
                                            <th>Comentarios</th>
                                            <th>Abogado</th>
                                            <th>Cliente</th>
                                            <th>Usuario</th>
                                            <th width="10%">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id</th>
                                            <th>Categoria</th>
                                            <th>Descripcion</th>
                                            <th>Fecha y Hora</th>
                                            <th>Tipo de solicitud</th>
                                            <th>Observaciones</th>
                                            <th>Comentarios</th>
                                            <th>Abogado</th>
                                            <th>Cliente</th>
                                            <th>Usuario</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </tfoot>
                                    <% Casos listaCasos = (Casos) request.getSession().getAttribute("listaCasos");%>
                                    <tbody>
                                        <tr>
                                            <td><%=listaCasos.getId_casos()%></td>
                                            <td><%=listaCasos.getCategoria_caso()%></td>
                                            <td><%=listaCasos.getDescripcion()%></td>
                                            <td><%=listaCasos.getFecha()%></td>
                                            <td><%=listaCasos.getTipo_solicitud()%></td>
                                            <td><%=listaCasos.getObservaciones()%></td>
                                            <td><%=listaCasos.getComentarios()%></td>
                                            <td><%=listaCasos.getAboga().getNombre()%></td>
                                            <td><%=listaCasos.getClien().getNombre()%></td>
                                            <td><%=listaCasos.getUnUsuario().getUsuarios()%></td>
                                            <td>
                                                <%
                                                String rol = (String) request.getSession().getAttribute("rol");
                                                if ("Admin".equals(rol) && "Auxiliar Administrativo".equals(rol)) {
                                                   %>
                                                <form id="eliminar" action="svEliminarCaso" method="POST" style="float: left; margin-right: 10px">
                                                    <button class="btn btn-outline-danger btn-block" title="Eliminar Registro">
                                                        <i class="fa fa-trash" aria-hidden="true"></i>
                                                    </button>
                                                    <input type="Hidden" name="id" value="<%=listaCasos.getId_casos()%>">
                                                </form>
                                                <form name="editar" action="svEditCaso" method="GET">
                                                    <button class="btn btn-outline-info btn-block" title="Editar Registro">
                                                        <i class="fa fa-pencil" aria-hidden="true"></i>
                                                    </button>
                                                    <input type="Hidden" name="id" value="<%=listaCasos.getId_casos()%>">
                                                </form>
                                                <br>
                                                <% } %>
                                                <form name="estado" action="svEstado" method="GET">
                                                    <button class="btn btn-outline-primary btn-block" title="Ver Estado">
                                                        <i class="fa fa-circle" aria-hidden="true"></i>
                                                    </button> 
                                                    <input type="Hidden" name="id" value="<%=listaCasos.getId_casos()%>">
                                                </form>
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

