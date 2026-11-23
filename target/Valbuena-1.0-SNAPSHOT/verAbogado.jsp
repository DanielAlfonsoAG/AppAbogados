
<%@page import="Logica.Controladora"%>
<%@page import="Logica.Abogado"%>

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
                                            <th>Dni</th>
                                            <th>Especialidad</th>
                                            <th>Nombre</th>
                                            <th>Apellidos</th>
                                            <th>Direccion</th>
                                            <th>Telefono</th>
                                            <th>Usuarios</th>
                                            <th width="10%">Acciones</th>
                                        </tr>
                                    </thead>
                                    <tfoot>
                                        <tr>
                                            <th>Id</th>
                                            <th>Dni</th>
                                            <th>Especialidad</th>
                                            <th>Nombre</th>
                                            <th>Apellidos</th>
                                            <th>Direccion</th>
                                            <th>Telefono</th>
                                            <th>Usuarios</th>
                                            <th>Acciones</th>
                                        </tr>
                                    </tfoot>
                                    <% List<Abogado> listaAbogados = (List) request.getSession().getAttribute("listaAbogados");
                                    %>
                                    <tbody>
                                        <% for (Abogado Abo : listaAbogados) {%>
                                        <tr>
                                            <td><%=Abo.getId()%></td>
                                            <td><%=Abo.getDni()%></td>
                                            <td><%=Abo.getEspecialidad()%></td>
                                            <td><%=Abo.getNombre()%></td>
                                            <td><%=Abo.getApellidos()%></td>
                                            <td><%=Abo.getDireccion()%></td>
                                            <td><%=Abo.getTelefono()%></td>
                                            <td><%=Abo.getUnUsuario().getUsuarios()%></td>
                                            <td>
                                                <form id="eliminar" action="svEliminarAboga" method="POST" style="float: left; margin-right: 10px">
                                                    <button class="btn btn-outline-danger btn-block" title="Eliminar Registro">
                                                        <i class="fa fa-trash" aria-hidden="true"></i>
                                                    </button>
                                                    <input type="Hidden" name="id" value="<%=Abo.getId()%>">
                                                </form>
                                                <form name="editar" action="svEditAboga" method="GET">
                                                    <button class="btn btn-outline-info btn-block" title="Editar Registro">
                                                        <i class="fa fa-pencil" aria-hidden="true"></i>
                                                    </button>
                                                    <input type="Hidden" name="id" value="<%=Abo.getId()%>">
                                                </form>
                                            </td>
                                        </tr>
                                        <% }%>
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

