package Logica;

import Logica.Casos;
import Logica.Usuario;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2024-11-12T18:56:17")
@StaticMetamodel(Abogado.class)
public class Abogado_ extends Persona_ {

    public static volatile SingularAttribute<Abogado, Usuario> unUsuario;
    public static volatile SingularAttribute<Abogado, String> especialidad;
    public static volatile ListAttribute<Abogado, Casos> listaCasos;

}