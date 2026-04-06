package mx.unam.dgtic.mher.service.citaServices;


import mx.unam.dgtic.mher.model.dto.Request.CitaApiRequest;
import mx.unam.dgtic.mher.model.dto.Request.CitasRequest;
import mx.unam.dgtic.mher.model.dto.Response.CitasResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ICitaService {
    List<CitasResponse> findAll();
    CitasResponse findById(Integer id);
    CitasResponse findByIdWithRelations(Integer id);
    CitasResponse findByIdWithDoctorAndSpecialities(Integer id);
    CitasResponse save(CitasRequest clienteDTO);
    CitasResponse saveApi(CitaApiRequest request);
    void deleteById(Integer id);
    Page<CitasResponse> findByPage(Pageable pageable, @Param("search") String search);
    public void update(CitasRequest request);
    public CitasResponse updateApi(Integer id,CitaApiRequest request);
    public boolean existeCita(Integer doctorId, Integer pacienteId, LocalDateTime citaInicio, LocalDateTime citaFin);
    public void deleteCita(Integer id);

}
