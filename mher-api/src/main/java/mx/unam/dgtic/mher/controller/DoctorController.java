package mx.unam.dgtic.mher.controller;

import mx.unam.dgtic.mher.model.dto.Request.DoctorRequest;
import mx.unam.dgtic.mher.model.dto.Request.DoctorUpdateRequest;
import mx.unam.dgtic.mher.model.dto.Response.DoctorResponse;
import mx.unam.dgtic.mher.service.doctorService.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.Doc;
import java.util.List;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    @Autowired
    DoctorService doctorService;


    @GetMapping("/")
    public ResponseEntity<List<DoctorResponse>> getDoctors()
    {
        return  ResponseEntity.ok(doctorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getDcotorByiD(@PathVariable Integer id)
    {
        DoctorResponse doctorResponse = doctorService.findById(id);
        if (doctorResponse == null) {
            return ResponseEntity.notFound().build();
        }
        return  ResponseEntity.ok(doctorResponse);
    }

    @PostMapping("/")
    public ResponseEntity<DoctorResponse> createDoctor(@RequestBody DoctorRequest doctorRequest)
    {
        DoctorResponse addDoctor = doctorService.save(doctorRequest);
        return  ResponseEntity.ok(addDoctor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponse> updateDoctor(@PathVariable Integer id,@RequestBody DoctorUpdateRequest doctorRequest)
    {
        DoctorResponse doctorResponse = doctorService.udpate(id, doctorRequest);
        return  ResponseEntity.ok(doctorResponse);
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<DoctorResponse> deleteDoctor(@PathVariable Integer id)
    {
        doctorService.deleteById(id);
        return  ResponseEntity.ok().build();
    }



}
