package mx.unam.dgtic.mher.controller;

import mx.unam.dgtic.mher.model.Entities.Paciente;
import mx.unam.dgtic.mher.model.dto.Request.PacienteRequest;
import mx.unam.dgtic.mher.model.dto.Response.PacienteResponse;
import mx.unam.dgtic.mher.service.pacienteService.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paciente")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping("/")
    public ResponseEntity<List<PacienteResponse>> getPacientes(){


        return  ResponseEntity.ok(pacienteService.findAll());
    }

    @GetMapping("/{id}")
    public  ResponseEntity<PacienteResponse> getPacienteById(@PathVariable Integer id)
    {
        PacienteResponse pacienteResponse = pacienteService.findById(id);
        if (pacienteResponse == null) {
            return ResponseEntity.notFound().build(); // 👈 404
        }


        return  ResponseEntity.ok(pacienteResponse);
    }

    @PostMapping("/")
    public ResponseEntity<PacienteResponse> createPaciente(@RequestBody PacienteRequest pacienteRequest)
    {
        PacienteResponse addPaciente = pacienteService.save(pacienteRequest);
        return  ResponseEntity.ok(addPaciente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponse> updatePaciente(@PathVariable Integer id, @RequestBody PacienteRequest request)
    {
        PacienteResponse pacienteResponse = pacienteService.update(id,request);
        return  ResponseEntity.ok(pacienteResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<PacienteResponse> deletePaciente(@PathVariable Integer id)
    {
        pacienteService.deleteById(id);
        return  ResponseEntity.ok().build();
    }

}
