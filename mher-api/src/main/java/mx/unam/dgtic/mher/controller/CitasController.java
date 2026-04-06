package mx.unam.dgtic.mher.controller;

import mx.unam.dgtic.mher.model.dto.Request.CitaApiRequest;
import mx.unam.dgtic.mher.model.dto.Request.CitasRequest;
import mx.unam.dgtic.mher.model.dto.Response.CitasResponse;
import mx.unam.dgtic.mher.service.citaServices.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitasController {

    @Autowired
    CitaService citaService;

    @GetMapping("/")
    public ResponseEntity<List<CitasResponse>> getCitas(){
        return  ResponseEntity.ok(citaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitasResponse> getCitaByiD(@PathVariable Integer id)
    {
        CitasResponse citasResponse = citaService.findById(id);
        if (citasResponse == null) {
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(citasResponse);
    }

    @PostMapping("/")
    public ResponseEntity<CitasResponse> createita(@RequestBody CitaApiRequest request)
    {
        CitasResponse addCita = citaService.saveApi(request);
        return  ResponseEntity.ok(addCita);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CitasResponse> updateCita(@PathVariable Integer id,@RequestBody CitaApiRequest request)
    {
        CitasResponse updateCita = citaService.updateApi(id, request);
        return  ResponseEntity.ok(updateCita);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<CitasResponse> deleteCita(@PathVariable Integer id)
    {
        citaService.deleteCita(id);
        return ResponseEntity.ok().build();
    }




}
