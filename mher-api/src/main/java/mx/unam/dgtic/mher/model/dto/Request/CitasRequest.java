package mx.unam.dgtic.mher.model.dto.Request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import mx.unam.dgtic.mher.model.dto.Response.DoctorNameResponse;
import mx.unam.dgtic.mher.model.dto.Response.PacienteResponse;
import mx.unam.dgtic.mher.validation.citaValidations.HorarioNoValido;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CitasRequest {
    private Integer citaId;

    @NotNull(message = "La fecha y hora son requeridas")
    @Future(message = "La fecha y horas no pueden ser anteriores al día actual")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime citaInicio;

    @NotNull(message = "La duración en minutos es requerida")
    @HorarioNoValido
    private Integer addMinutes;


    @Valid
    private EspecialidadRequest especialidad;

    @Valid
    private DoctorNameResponse doctor;

    @NotNull(message = "El paciente es obligatorio")
    @Valid
    private PacienteResponse paciente;

}
