
<%@page import="java.time.LocalDateTime"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="Logica.Casos"%>
<%@page import="Logica.Controladora"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<nav class="sb-topnav navbar navbar-expand navbar-dark bg-blue">
            <!-- Navbar Brand-->
            <a class="navbar-brand ps-3" href="index.jsp">Valbuena Abogados</a>
            <!-- Sidebar Toggle-->
            <button class="btn btn-link btn-sm order-1 order-lg-0 me-4 me-lg-0" id="sidebarToggle" href="#!"><i class="fas fa-bars"></i></button>
            <!-- Navbar Search-->
            
            <form class="d-none d-md-inline-block form-inline ms-auto me-0 me-md-3 my-2 my-md-0">
<!--                <div class="input-group">
                    <input class="form-control" type="text" placeholder="Buscar..." aria-label="Buscar..." aria-describedby="btnNavbarSearch" />
                    <button class="btn btn-primary" id="btnNavbarSearch" type="button"><i class="fas fa-search"></i></button>
                </div>-->
            </form>
            
            <!-- Navbar-->
            <ul class="navbar-nav ms-auto ms-md-0 me-3 me-lg-4">
                
                <%
                    Controladora control = new Controladora();
                    List<Casos> ListaEventos = new ArrayList<Casos>();

                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDateTime fecha = LocalDateTime.now();
                    String fechaFormateada = fecha.format(formatter);
                    if (request.getSession().getAttribute("id_usuario") != null) {
                        int idUsu = (int) request.getSession().getAttribute("id_usuario");
                        ListaEventos = control.listaCasosHoy(idUsu, fechaFormateada);
                    }
                    int nEventos = ListaEventos.size();
                    
                %>
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        <i class="fa fa-bell" aria-hidden="true"></i>
                        <% 
                            if (nEventos > 0) {%>
                        <span class="badge badge-danger"><%= nEventos%></span> <!-- Muestra el número de notificaciones -->
                        <% } %>
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="navbarDropdown">
                        <% if (nEventos == 0) { %>
                        <li><span class="dropdown-item">No hay notificaciones</span></li>
                            <% } else { %>
                            <%for (Casos cas1 : ListaEventos) {%>
                        <li>
                            <form class="dropdown-item" name="MiCaso" action="svUnCaso" method="POST">
                                <button class="dropdown-item " title="Editar Registro">
                                    <strong>Caso ID:</strong> <%= cas1.getId_casos()%> <br>
                                    <strong>Fecha:</strong> <%= cas1.getFecha()%> <br>
                                    <strong>Cliente</strong> <%= cas1.getClien().getNombre()%> <br>
                                    <strong>Abogado</strong> <%= cas1.getAboga().getNombre()%>
                                </button>
                                <input type="Hidden" name="id" value="<%=cas1.getId_casos()%>">
                            </form>
                        </li>
                        <li><hr class="dropdown-divider"></li>
                            <% } %>
                            <% }%>
                    </ul>
                </li>
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" id="navbarDropdown" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false"><i class="fas fa-user fa-fw"></i><%=request.getSession().getAttribute("usuarios")%></a>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="navbarDropdown">
                        <form name="editar" action="svEditusu" method="GET">
                            <button class="dropdown-item" title="Editar Registro">
                                Editar Perfil
                            </button>
                            <input type="Hidden" name="id" value="<%=request.getSession().getAttribute("id_usuario")%>">
                        </form>
                        <form name="MisCasos" action="svMicaso" method="POST">
                            <button class="dropdown-item" title="Editar Registro">
                                Mis Casos
                            </button>
                            <input type="Hidden" name="id" value="<%=request.getSession().getAttribute("id_usuario")%>">
                        </form>
                        <li><a class="dropdown-item" href="svLogin">Cerrar sesión</a></li>
                    </ul>
                </li>
            </ul>
        </nav>
