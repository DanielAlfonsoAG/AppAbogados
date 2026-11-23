package Logica;

import Logica.Abogado;
import Logica.Cliente;
import Logica.Usuario;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2024-11-12T18:56:17")
@StaticMetamodel(LogCasos.class)
public class LogCasos_ { 

    public static volatile SingularAttribute<LogCasos, String> descripcion;
    public static volatile SingularAttribute<LogCasos, Usuario> unUsuario;
    public static volatile SingularAttribute<LogCasos, String> fecha;
    public static volatile SingularAttribute<LogCasos, String> archivos;
    public static volatile SingularAttribute<LogCasos, String> categoria_caso;
    public static volatile SingularAttribute<LogCasos, String> observaciones;
    public static volatile SingularAttribute<LogCasos, Integer> id_Logcasos;
    public static volatile SingularAttribute<LogCasos, String> tipo_solicitud;
    public static volatile SingularAttribute<LogCasos, Cliente> clien;
    public static volatile SingularAttribute<LogCasos, String> comentarios;
    public static volatile SingularAttribute<LogCasos, Abogado> aboga;

}