package mx.unam.dgtic.mher.model.dto.Request;

import lombok.*;
import mx.unam.dgtic.mher.model.dto.Response.EspecialidadResponse;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorUpdateRequest {

    private String nombre;
    private String apellidos;
    private char genero;
    private boolean active;
    private String cedulaProfesional;
    private Integer especialidadId;

}
