package ec.edu.espe.agrosmart.config;

import ec.edu.espe.agrosmart.model.ProductoBase;
import ec.edu.espe.agrosmart.repository.ProductoBaseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductoBaseRepository repository;

    public DataSeeder(ProductoBaseRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            // 3 Productos VÁLIDOS (Banano)
            ProductoBase p1 = new ProductoBase("Banano Cavendish Premium", "Banano", new BigDecimal("14.50"), 500, "Cajas de banano de alta calidad para exportación mayorista.");
            ProductoBase p2 = new ProductoBase("Banano Orgánico Certificado", "Banano", new BigDecimal("18.00"), 300, "Banano libre de químicos ideal para cadenas sostenibles.");
            ProductoBase p3 = new ProductoBase("Plátano Verde Hartón", "Banano", new BigDecimal("12.00"), 400, "Plátano para procesamiento industrial y supermercados.");

            repository.saveAll(List.of(p1, p2, p3));
            System.out.println("✅ Siembra de datos completada: 3 productos de Banano creados.");

            // Intento de guardar 2 productos INVÁLIDOS
            try {
                repository.save(new ProductoBase("", "Banano", new BigDecimal("10.00"), 100, "Nombre vacío"));
            } catch (Exception e) {
                System.out.println("❌ Producto inválido rechazado correctamente.");
            }
        }
    }
}