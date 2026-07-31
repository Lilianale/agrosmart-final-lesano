package ec.edu.espe.agrosmart.repository;

import ec.edu.espe.agrosmart.model.ProductoBase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoBaseRepository extends JpaRepository<ProductoBase, Long> {
    List<ProductoBase> findByCategoriaIgnoreCase(String categoria);
}