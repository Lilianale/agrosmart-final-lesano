package ec.edu.espe.agrosmart.controller;

import ec.edu.espe.agrosmart.dto.ProductoDTO;
import ec.edu.espe.agrosmart.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    // 1. GET /api/productos -> Listar todos los productos
    @GetMapping
    public Flux<ProductoDTO> listarTodos() {
        return service.obtenerTodos();
    }

    // 2. GET /api/productos/{id} -> Obtener por ID
    @GetMapping("/{id}")
    public Mono<ResponseEntity<ProductoDTO>> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // 3. GET /api/productos/categoria/{categoria} -> Filtrar por categoría (ej: Banano)
    @GetMapping("/categoria/{categoria}")
    public Flux<ProductoDTO> listarPorCategoria(@PathVariable String categoria) {
        return service.obtenerPorCategoria(categoria);
    }

    // 4. POST /api/productos -> Crear un producto nuevo
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductoDTO> crearProducto(@Valid @RequestBody ProductoDTO dto) {
        return service.guardar(dto);
    }
}