
<%@page contentType="text/html" pageEncoding="UTF-8"%>
                <nav class="sb-sidenav accordion sb-sidenav-dark" id="sidenavAccordion">
                    <div class="sb-sidenav-menu">
                        <div class="nav">
                            <a class="nav-link" href="index.jsp">
                                <div class="sb-nav-link-icon"><i class="fa-solid fa-ellipsis"></i></div>
                                Menú Principal
                            </a>
                            <div class="sb-sidenav-menu-heading">Interface</div>
                            <%
                                String rol = (String) request.getSession().getAttribute("rol");
                                if ("Admin".equals(rol)) {
                            %>
                            <a class="nav-link collapsed" href="#" data-bs-toggle="collapse" data-bs-target="#collapseLayouts" aria-expanded="false" aria-controls="collapseLayouts">
                                <div class="sb-nav-link-icon"><i class="fas fa-columns"></i></div>
                                Gestión de Usuarios
                                <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                            </a>
                            <div class="collapse" id="collapseLayouts" aria-labelledby="headingOne" data-bs-parent="#sidenavAccordion">
                                <nav class="sb-sidenav-menu-nested nav">
                                    <a class="nav-link" href="svUsuario">Ver Usuario</a>
                                    <a class="nav-link" href="altaUsuario.jsp">Crear Usuarios</a>
                                </nav>
                            </div>
                            <% } %>
                            <a class="nav-link collapsed" href="#" data-bs-toggle="collapse" data-bs-target="#collapsePages" aria-expanded="false" aria-controls="collapsePages">
                                <div class="sb-nav-link-icon"><i class="fas fa-book-open"></i></div>
                                Casos
                                <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                            </a>
                            <div class="collapse" id="collapsePages" aria-labelledby="headingTwo" data-bs-parent="#sidenavAccordion">
                                <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPages">
                                    <%
                                        if ("Usuario".equals(rol) ) {
                                    %>
                                    <form name="MiCaso" action="svMicaso" method="POST">
                                        <button class="dropdown-item nav-link collapsed" title="Editar Registro">
                                            Mis Casos
                                        </button>
                                        <input type="Hidden" name="id" value="<%=request.getSession().getAttribute("id_usuario")%>">
                                    </form>
                                    <% } %>
                                    <%
                                        if ("Admin".equals(rol) || "Abogado".equals(rol) || "Auxiliar Administrativo".equals(rol)) {
                                    %>
                                    <a class="nav-link collapsed" href="svCaso">
                                        Ver Casos
                                    </a>
                                    <a class="nav-link collapsed" href="altaCaso.jsp" >
                                        Crear Casos
                                    </a>
                                    <a class="nav-link collapsed" href="svHistorialCasos" >
                                        Historial Casos
                                    </a>
                                    <% } %>
                                </nav>
                            </div>
                            
                            <%
                                if ("Admin".equals(rol) || "Auxiliar Administrativo".equals(rol)) {
                            %>
                            <a class="nav-link collapsed" href="#" data-bs-toggle="collapse" data-bs-target="#collapseCliente" aria-expanded="false" aria-controls="collapsePages">
                                <div class="sb-nav-link-icon"><i class="fas fa-book-open"></i></div>
                                Clientes
                                <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                            </a>
                            <div class="collapse" id="collapseCliente" aria-labelledby="headingTwo" data-bs-parent="#sidenavAccordion">
                                <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPages">
                                    <a class="nav-link collapsed" href="svCliente" aria-expanded="false">
                                        Ver Cliente
                                    </a>
                                    <a class="nav-link collapsed" href="altaCliente.jsp">
                                        Crear Clientes
                                    </a>
                                </nav>
                            </div>
                            <% } %>
                            <%
                                if ("Admin".equals(rol) || "Auxiliar Administrativo".equals(rol)) {
                            %>
                            <a class="nav-link collapsed" href="#" data-bs-toggle="collapse" data-bs-target="#collapseAbogado" aria-expanded="false" aria-controls="collapsePages">
                                <div class="sb-nav-link-icon"><i class="fas fa-book-open"></i></div>
                                Abogados
                                <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                            </a>
                            <div class="collapse" id="collapseAbogado" aria-labelledby="headingTwo" data-bs-parent="#sidenavAccordion">
                                <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPages">
                                    <a class="nav-link collapsed" href="svAbogado" aria-expanded="false">
                                        Ver Abogados
                                    </a>
                                    <a class="nav-link collapsed" href="altaAbogado.jsp">
                                        Crear Abogados
                                    </a>
                                </nav>
                            </div>
                            <% } %>
                        </div>
                    </div>
                    <div class="sb-sidenav-footer">
                        <div class="small">logueado como:</div>
                        <%=request.getSession().getAttribute("usuarios")%>
                        <%=request.getSession().getAttribute("rol")%>
                    </div>
                </nav>
