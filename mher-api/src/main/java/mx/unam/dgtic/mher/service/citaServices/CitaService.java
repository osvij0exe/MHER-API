package mx.unam.dgtic.mher.service.citaServices;

import mx.unam.dgtic.mher.model.Entities.Cita;
import mx.unam.dgtic.mher.model.Entities.Doctor;
import mx.unam.dgtic.mher.model.Entities.Especialidad;
import mx.unam.dgtic.mher.model.Entities.Paciente;
import mx.unam.dgtic.mher.model.dto.Mappers.CitasMapper;
import mx.unam.dgtic.mher.model.dto.Request.CitaApiRequest;
import mx.unam.dgtic.mher.model.dto.Request.CitasRequest;
import mx.unam.dgtic.mher.model.dto.Response.CitasResponse;
import mx.unam.dgtic.mher.repository.citas.ICitaRepository;
import mx.unam.dgtic.mher.repository.doctores.IDoctorRepository;
import mx.unam.dgtic.mher.repository.pacientes.IPacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.query.PreprocessedQuery;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitaService implements  ICitaService{

    @Autowired
    private ICitaRepository citaRepository;

    @Autowired
    private CitasMapper citasMapper;

    @Autowired
    private IPacienteRepository pacienteRepository;

    @Autowired
    private IDoctorRepository doctorRepository;


    @Override
    public List<CitasResponse> findAll() {
        List<Cita> citas =  citaRepository.findAll();

        return CitasMapper.ToDtoCollection(citas);
    }

    @Override
    public CitasResponse findById(Integer id) {
        Optional<Cita>  cita = citaRepository.findById(id);

        //Validar

        CitasResponse response = CitasMapper.ToDto(cita.get());

        return response;
    }

    @Override
    public CitasResponse findByIdWithRelations(Integer id) {
         Cita cita = citaRepository.findByIdWithRelations(id).orElse(null);
         return  CitasMapper.ToDto(cita);
    }

    @Override
    public CitasResponse findByIdWithDoctorAndSpecialities(Integer id) {
        Cita cita = citaRepository.findByIdWithDoctorAndEspecialidad(id);
        return  CitasMapper.ToDto(cita);
    }

    @Override
    public CitasResponse save(CitasRequest citaRequest) {

        Cita cita = CitasMapper.ToEntity((citaRequest));


        Cita citaSaved = citaRepository.save(cita);


        return CitasMapper.ToDto(citaSaved);
    }

    @Override
    public CitasResponse saveApi(CitaApiRequest request) {
        Cita cita = new Cita();
        cita.setCitaInicio(request.getCitaInicio());
        cita.setCitaEstado("pendiente");
        cita.setCitaFin(request.getCitaInicio().plusMinutes(request.getAddMinutes()));

        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElse(null);
        cita.setPaciente(paciente);

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElse(null);
        cita.setDoctor(doctor);

        citaRepository.save(cita);

        return CitasMapper.ToDto(cita);
    }

    @Override
    public void deleteById(Integer id) {
        citaRepository.deleteById(id);

    }

    @Override
    public Page<CitasResponse> findByPage(Pageable pageable, @Param("search") String search) {


        List<CitasResponse> citas = citaRepository.obtenerCitasPendientes(search)
                .stream()
                .map(CitasMapper::ToDto)
                .toList();

        int start = Math.min((int)pageable.getOffset(), citas.size());
        int end = Math.min((start + pageable.getPageSize()), citas.size());
        return new PageImpl<>(citas.subList(start,end),pageable, citas.size());

    }

    @Override
    public boolean existeCita(Integer doctorId, Integer pacienteId, LocalDateTime citaInicio, LocalDateTime citaFin) {
        boolean existe = citaRepository.existeCita(doctorId,pacienteId,citaInicio,citaFin);

        return  existe;
    }

    @Override
    public void deleteCita(Integer id) {
        citaRepository.deleteById(id);
    }

    public void update(CitasRequest request) {
        // Busca la cita existente por ID
        Cita citaExistente = citaRepository.findById(request.getCitaId())
                .orElseThrow(() -> new RuntimeException("Cita no encontrada"));

        // Actualiza solo los campos modificables
        citaExistente.setCitaInicio(request.getCitaInicio());
        citaExistente.setCitaFin(request.getCitaInicio().plusMinutes(request.getAddMinutes()));
        Doctor doctor = new Doctor();
        doctor.setId(request.getDoctor().getDoctorId());
        citaExistente.setDoctor(doctor);
        Especialidad especialidad = new Especialidad();
        especialidad.setId(request.getEspecialidad().getEspecialidadId());
        doctor.setEspecialidad(especialidad);
        citaRepository.save(citaExistente);
    }

    @Override
    public CitasResponse updateApi(Integer id, CitaApiRequest request) {
        Cita cita = citaRepository.findById(id).orElse(null);
        cita.setCitaInicio(request.getCitaInicio());
        cita.setCitaEstado("pendiente");
        cita.setCitaFin(request.getCitaInicio().plusMinutes(request.getAddMinutes()));

        Paciente paciente = pacienteRepository.findById(request.getPacienteId())
                .orElse(null);
        cita.setPaciente(paciente);

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElse(null);
        cita.setDoctor(doctor);

        citaRepository.save(cita);

        return CitasMapper.ToDto(cita);
    }
}
