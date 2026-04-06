package mx.unam.dgtic.mher.service.pacienteService;


import mx.unam.dgtic.mher.model.dto.Request.PacienteRequest;
import mx.unam.dgtic.mher.model.dto.Response.PacienteCitasResponse;
import mx.unam.dgtic.mher.model.dto.Response.PacienteResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IPacienteService {
    List<PacienteResponse> findAll();
    PacienteResponse findById(Integer id);
    PacienteResponse save(PacienteRequest clienteDTO);
    PacienteResponse update(Integer id,PacienteRequest clienteDTO);
    PacienteResponse save(Integer id,PacienteRequest clienteDTO);
    void deleteById(Integer id);
    Page<PacienteResponse> findByPage(Pageable pageable, @Param("search")String search);
    PacienteCitasResponse findPacienteCitasById(Integer id);
}
