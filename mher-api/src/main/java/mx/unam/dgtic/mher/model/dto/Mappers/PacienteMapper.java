package mx.unam.dgtic.mher.model.dto.Mappers;


import mx.unam.dgtic.mher.model.Entities.Paciente;
import mx.unam.dgtic.mher.model.dto.Request.PacienteRequest;
import mx.unam.dgtic.mher.model.dto.Response.PacienteResponse;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PacienteMapper {
    public static Paciente ToEntity(PacienteRequest request)
    {
        Paciente paciente = new Paciente();
//        paciente.setId(request.getId());
        paciente.setNombre(request.getNombre());
        paciente.setApellidos(request.getApellidos());
        paciente.setGenero(request.getGenero());
        paciente.setFechaDeNacimiento(request.getFechaDeNacimiento());
        paciente.setActive(true);
        paciente.setNumeroDeSeguridad(request.getNumeroDeSeguridad());
        return paciente;

    };

    public static PacienteResponse ToDto(Paciente paciente)
    {
        PacienteResponse response = new PacienteResponse();
        response.setPacienteId(paciente.getId());
        response.setNombre(paciente.getNombre());
        response.setApellidos(paciente.getApellidos());
        response.setGenero(paciente.getGenero());
        response.setActive(paciente.isActive());
        response.setFechaDeNacimiento(paciente.getFechaDeNacimiento());
        response.setNumeroDeSeguridad(paciente.getNumeroDeSeguridad());
        return response;
    }

    public static List<PacienteResponse> ToDtoCollection(List<Paciente> pacientes)
    {
        List<PacienteResponse> response = pacientes.stream()
                .map(PacienteMapper::ToDto)
                .collect(Collectors.toList());
        return  response;
    };
}
