package mx.unam.dgtic.mher.repository.historiasClinicas;


import mx.unam.dgtic.mher.model.Entities.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IHistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Integer> {
}
