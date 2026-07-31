package ec.edu.espe.agrosmart.service;

import ec.edu.espe.agrosmart.dto.ProductoDTO;
import ec.edu.espe.agrosmart.model.ProductoBase;
import ec.edu.espe.agrosmart.repository.ProductoBaseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class ProductoServiceTest {

    @Mock
    private ProductoBaseRepository repository;

    @InjectMocks
    private ProductoService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testObtenerPorCategoriaBanano() {
        // Dado un producto de prueba
        ProductoBase p1 = new ProductoBase("Banano Cavendish", "Banano", new BigDecimal("14.50"), 500, "Para exportación");
        p1.setId(1L);

        when(repository.findByCategoriaIgnoreCase("Banano")).thenReturn(List.of(p1));

        // Ejecutar el flujo reactivo
        Flux<ProductoDTO> resultado = service.obtenerPorCategoria("Banano");

        // Validar con StepVerifier
        StepVerifier.create(resultado)
                .expectNextMatches(dto -> dto.getNombre().equals("Banano Cavendish") && dto.getCategoria().equals("Banano"))
                .verifyComplete();
    }

    @Test
    void testGuardarProductoReactivo() {
        ProductoBase pGuardado = new ProductoBase("Banano Orgánico", "Banano", new BigDecimal("18.00"), 300, "Certificado");
        pGuardado.setId(2L);

        when(repository.save(any(ProductoBase.class))).thenReturn(pGuardado);

        ProductoDTO dtoInput = new ProductoDTO(null, "Banano Orgánico", "Banano", new BigDecimal("18.00"), 300, "Certificado");

        Mono<ProductoDTO> resultado = service.guardar(dtoInput);

        StepVerifier.create(resultado)
                .expectNextMatches(dto -> dto.getId().equals(2L) && dto.getNombre().equals("Banano Orgánico"))
                .verifyComplete();
    }
}