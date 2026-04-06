package mx.unam.dgtic.mher.service.doctorService;


import mx.unam.dgtic.mher.model.Entities.Doctor;
import mx.unam.dgtic.mher.model.Entities.Especialidad;
import mx.unam.dgtic.mher.model.dto.Mappers.DoctorMapper;
import mx.unam.dgtic.mher.model.dto.Request.DoctorRequest;
import mx.unam.dgtic.mher.model.dto.Request.DoctorUpdateRequest;
import mx.unam.dgtic.mher.model.dto.Response.DoctorNameResponse;
import mx.unam.dgtic.mher.model.dto.Response.DoctorResponse;
import mx.unam.dgtic.mher.repository.doctores.IDoctorRepository;
import mx.unam.dgtic.mher.repository.especialidades.IEspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService implements IDoctorService{

    @Autowired
    IDoctorRepository doctorRepository;

    @Autowired
    IEspecialidadRepository especialidadRepository;

    @Override
    public List<DoctorResponse> findAll() {

        List<DoctorResponse> doctorResponse = doctorRepository.findAll()
                .stream()
                .map(DoctorMapper::ToDto)
                .toList();

        return  doctorResponse;

    }

    @Override
    public DoctorResponse findById(Integer id) {
        Doctor doctor = doctorRepository.findById(id).orElse(null);
        if (doctor == null) {
            return null;
        }
        return DoctorMapper.ToDto(doctor);
    }


    @Override
    public DoctorResponse save(DoctorRequest doctorDTO) {

        Doctor doctor = DoctorMapper.ToEntity(doctorDTO);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return DoctorMapper.ToDto(savedDoctor);
    }

    @Override
    public void deleteById(Integer id) {
        doctorRepository.deleteById(id);

    }

    @Override
    public Page<DoctorResponse> findByPage(Pageable pageable) {
        return null;
    }

    @Override
    public List<DoctorNameResponse> findDoctorByEspecialidad(Integer id) {

        List<DoctorNameResponse> doctores = doctorRepository.findDoctorByEspecialidad(id);
        return doctores;
    }

    @Override
    public DoctorResponse udpate(Integer id, DoctorUpdateRequest request) {

        Doctor doctor = doctorRepository.findById(id).get();
        doctor.setNombre(request.getNombre());
        doctor.setApellidos(request.getApellidos());
        doctor.setCedulaProfesional(request.getCedulaProfesional());
        doctor.setGenero(request.getGenero());
        doctor.setActive(true);

        Especialidad especialidad = especialidadRepository
                .findById(request.getEspecialidadId())
                .orElse(null);

        doctor.setEspecialidad(especialidad);

        doctorRepository.save(doctor);
        return DoctorMapper.ToDto(doctor);

    }
}
