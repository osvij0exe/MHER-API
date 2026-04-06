package mx.unam.dgtic.mher.repository.recetarios;

import mx.unam.dgtic.mher.model.Entities.Recetario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRecetarioRepository extends JpaRepository<Recetario,Integer> {
}
