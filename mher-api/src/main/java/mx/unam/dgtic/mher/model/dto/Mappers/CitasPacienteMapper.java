package mx.unam.dgtic.mher.model.dto.Mappers;


import mx.unam.dgtic.mher.model.Entities.Cita;
import mx.unam.dgtic.mher.model.dto.Response.CitasPacienteResponse;
import mx.unam.dgtic.mher.model.dto.Response.DoctorResponse;

import java.util.List;

public class CitasPacienteMapper {

    public static CitasPacienteResponse ToDto(Cita cita){
        if (cita == null) return null;

        CitasPacienteResponse response = new CitasPacienteResponse();
        response.setCitaId(cita.getId());
        response.setCitaInicio(cita.getCitaInicio());
        response.setCitaFin(cita.getCitaFin());
        response.setCitaEstado(cita.getCitaEstado());
        if (cita.getDoctor() != null) {
            DoctorResponse doctorResponse = DoctorMapper.ToDto(cita.getDoctor());
            response.setDoctor(doctorResponse);
        }
        return response;
    }

    public static List<CitasPacienteResponse> ToDtoCollection(List<Cita> citas)
    {
        List<CitasPacienteResponse> responses = citas
                .stream()
                .map(CitasPacienteMapper ::ToDto)
                .toList();

        return  responses;
    }


}
