package mx.unam.dgtic.mher.service.doctorService;

import mx.unam.dgtic.mher.model.dto.Request.DoctorRequest;
import mx.unam.dgtic.mher.model.dto.Request.DoctorUpdateRequest;
import mx.unam.dgtic.mher.model.dto.Response.DoctorNameResponse;
import mx.unam.dgtic.mher.model.dto.Response.DoctorResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IDoctorService {
    List<DoctorResponse> findAll();
    DoctorResponse findById(Integer id);
    DoctorResponse save(DoctorRequest doctorDTO);
    void deleteById(Integer id);
    Page<DoctorResponse> findByPage(Pageable pageable);
    List<DoctorNameResponse> findDoctorByEspecialidad(Integer id);
    DoctorResponse udpate(Integer id, DoctorUpdateRequest request);
}
