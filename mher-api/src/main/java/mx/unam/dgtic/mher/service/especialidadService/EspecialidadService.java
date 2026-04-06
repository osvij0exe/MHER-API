package mx.unam.dgtic.mher.service.especialidadService;


import mx.unam.dgtic.mher.model.Entities.Especialidad;
import mx.unam.dgtic.mher.model.dto.Mappers.EspecialidadMapper;
import mx.unam.dgtic.mher.model.dto.Request.EspecialidadRequest;
import mx.unam.dgtic.mher.model.dto.Response.EspecialidadResponse;
import mx.unam.dgtic.mher.repository.especialidades.IEspecialidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EspecialidadService implements IEspecialidadService{

    @Autowired
    IEspecialidadRepository especialidadRepository;

    @Override
    public List<EspecialidadResponse> findAll() {
        return especialidadRepository.findAll()
                .stream()
                .map(e -> new EspecialidadResponse(
                        e.getId(),
                        e.getNombreEspecialidad()
                ))
                .toList();
    }

    @Override
    public EspecialidadResponse findById(Integer id) {
        Optional<Especialidad> especialidad =  especialidadRepository.findById(id);

        if(!especialidad.isPresent())
        {
            return  null;
        }
        EspecialidadResponse response = EspecialidadMapper.ToDto(especialidad.get());
        return  response;
    }

    @Override
    public void deleteById(Integer id) {
        especialidadRepository.deleteById(id);
    }

    @Override
    public Page<EspecialidadResponse> findByPage(Pageable pageable) {
        return null;
    }

    @Override
    public EspecialidadResponse save(EspecialidadResponse especialidadRequest) {
        Especialidad especialidad = EspecialidadMapper.ToEntity(especialidadRequest);
        especialidadRepository.save(especialidad);
        return EspecialidadMapper.ToDto(especialidad);
    }

    @Override
    public EspecialidadResponse update(Integer id, EspecialidadResponse especialidadResponse) {

        Especialidad especialidad = especialidadRepository.findById(id).get();
        especialidad.setNombreEspecialidad(especialidadResponse.getNombreEspecialidad());
        especialidadRepository.save(especialidad);
        return  EspecialidadMapper.ToDto(especialidad);
    }



}
