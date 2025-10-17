package gm.zona_fit.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data //con esta anotacion se generan los metodos get y set, por el proyecto de lombok
@NoArgsConstructor  //agregamos el constructor vacio a la clase
@AllArgsConstructor  //agregamos constructor con todos los argumentos
@ToString
@EqualsAndHashCode

public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String apellido;
    private Integer membresia;
}
