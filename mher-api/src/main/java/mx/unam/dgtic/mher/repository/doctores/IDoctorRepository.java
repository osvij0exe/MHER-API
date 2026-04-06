package mx.unam.dgtic.mher.repository.doctores;


import mx.unam.dgtic.mher.model.Entities.Doctor;
import mx.unam.dgtic.mher.model.dto.Response.DoctorNameResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IDoctorRepository extends JpaRepository<Doctor,Integer> {

    @Query("""
            SELECT new mx.unam.dgtic.mher.model.dto.Response.DoctorNameResponse(d.id,CONCAT(d.nombre,' ',d.apellidos))
            FROM Doctor d
            JOIN d.especialidad e
            WHERE e.id = :especialidadId
            """)
    public List<DoctorNameResponse> findDoctorByEspecialidad(@Param("especialidadId")Integer especialidadId);

}
