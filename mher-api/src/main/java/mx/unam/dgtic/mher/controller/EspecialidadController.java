package mx.unam.dgtic.mher.controller;

import mx.unam.dgtic.mher.model.dto.Request.EspecialidadRequest;
import mx.unam.dgtic.mher.model.dto.Response.EspecialidadResponse;
import mx.unam.dgtic.mher.model.dto.Response.PacienteResponse;
import mx.unam.dgtic.mher.service.especialidadService.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidad")
public class EspecialidadController {

    @Autowired
    private EspecialidadService especialidadService;

    @GetMapping("/")
    public ResponseEntity<List<EspecialidadResponse>> getEspecialdiades()
    {
        return ResponseEntity.ok(especialidadService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EspecialidadResponse> getEspecialidadById(@PathVariable  Integer id)
    {
        EspecialidadResponse especialidad = especialidadService.findById(id);
        if(especialidad == null)
        {
            return  ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(especialidad);
    }

    @PostMapping("/")
    public  ResponseEntity<EspecialidadResponse> createEspecialidad(@RequestBody EspecialidadResponse especialidadRequest)
    {
        EspecialidadResponse especialidadResponse = especialidadService.save(especialidadRequest);
        return  ResponseEntity.ok(especialidadResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EspecialidadResponse> updateEspecialidad(@PathVariable Integer id, @RequestBody EspecialidadResponse request)
    {
        EspecialidadResponse especialidadResponse = especialidadService.update(id,request);
        return  ResponseEntity.ok(especialidadResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EspecialidadResponse> deteleteEspecialidad(@PathVariable Integer id)
    {
        especialidadService.deleteById(id);
        return  ResponseEntity.ok().build();
    }


}
