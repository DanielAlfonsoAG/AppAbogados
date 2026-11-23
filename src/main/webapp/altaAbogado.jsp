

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

                                <h4>Crear Abogados</h4>
                            </div>
                            <div class="card-body">
                                <form action="svAbogado" method="POST">
                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <div class="form-floating">
                                                <input class="form-control" name = "dni" id="dni" type="text" placeholder="Ingrese su dni" required/>
                                                <label for="inputUser">DNI</label>
                                            </div>
                                        </div>
                                        <div class="col-md-6">
                                            <div class="form-floating">
                                                <select class="form-control" id="especialidad" name="especialidad" required>
                                                    <option value="">--- Seleccione---</option>
                                                    <option value="Abogado">Abogado</option>
                                                </select>
                                                <label for="inputUser">Especialidad</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-6">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <input class="form-control" name = "nombre" id="nombre" type="text" placeholder="Ingrese su nombre" required/>
                                                <label for="inputUser">Nombre</label>
                                            </div>
                                        </div>
                                        <div class="col-md-6">
                                            <div class="form-floating">
                                                <input class="form-control" name = "apellidos" id="apellidos" type="text" placeholder="Ingrese sus apellidoss" required/>
                                                <label for="inputPassword">Apellidos</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">
                                        <div class="col-md-4">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <input class="form-control" name = "telefono" id="telefono" type="text" placeholder="Ingrese su nombre" required/>
                                                <label for="inputUser">Telefono/Celular</label>
                                            </div>
                                        </div>
                                        <div class="col-md-4">
                                            <div class="form-floating">
                                                <input class="form-control" name = "direccion" id="direccion" type="text" placeholder="Ingrese sus apellidoss" required/>
                                                <label for="inputUser">Direccion</label>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="row mb-3">

                                        <div class="col-md-6">
                                            <div class="form-floating mb-3 mb-md-0">
                                                <%  
                                                    Controladora control = new Controladora();
                                                    List<Usuario> listaUsuarios = new ArrayList<Usuario>();
                                                    listaUsuarios = control.getUsuario();
                                                %>    
                                                <select class="form-control" id="usuario" name="usuario" required>
                                                    <option></option>
                                                    <%
                                                        for (Usuario usu : listaUsuarios) {
                                                    %>
                                                    <option value="<%=usu.getId_usuario()%>"><%=usu.getUsuarios()%></option>
                                                    <%
                                                        }
                                                    %>
                                                </select>    
                                                <label for="inputUser">asignar usuario</label>
                                            </div>
                                        </div>
                                    </div>       
                                    <div class="row mb-3">
                                        <div class="col-md-3">
                                            <div class="mt-4 md-0">
                                                <div class="d-grid">
                                                    <button class="btn btn-primary btn-block" type="submit">Crear Abogado</button>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="col-md-3">
                                            <div class="mt-4 md-0">
                                                <div class="d-grid">
                                                    <a class="btn btn-danger btn-block" href="svAbogado">Cancelar</a>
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

