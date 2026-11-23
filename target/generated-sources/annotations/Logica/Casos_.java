package Logica;

import Logica.Abogado;
import Logica.Cliente;
import Logica.Usuario;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2024-11-12T18:56:17")
@StaticMetamodel(Casos.class)
public class Casos_ { 

    public static volatile SingularAttribute<Casos, String> descripcion;
    public static volatile SingularAttribute<Casos, Usuario> unUsuario;
    public static volatile SingularAttribute<Casos, String> fecha;
    public static volatile SingularAttribute<Casos, Integer> id_casos;
    public static volatile SingularAttribute<Casos, String> estado;
    public static volatile SingularAttribute<Casos, String> archivos;
    public static volatile SingularAttribute<Casos, String> categoria_caso;
    public static volatile SingularAttribute<Casos, String> observaciones;
    public static volatile SingularAttribute<Casos, String> tipo_solicitud;
    public static volatile SingularAttribute<Casos, Cliente> clien;
    public static volatile SingularAttribute<Casos, String> comentarios;
    public static volatile SingularAttribute<Casos, Abogado> aboga;

}