package ec.edu.espe.agrosmart.service;

import ec.edu.espe.agrosmart.dto.ProductoDTO;
import ec.edu.espe.agrosmart.model.ProductoBase;
import ec.edu.espe.agrosmart.repository.ProductoBaseRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Service
public class ProductoService {

    private final ProductoBaseRepository repository;

    public ProductoService(ProductoBaseRepository repository) {
        this.repository = repository;
    }

    // Obtener todos los productos reactivamente
    public Flux<ProductoDTO> obtenerTodos() {
        return Mono.fromCallable(repository::findAll)
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .map(this::convertirADTO);
    }

    // Obtener producto por ID reactivamente
    public Mono<ProductoDTO> obtenerPorId(Long id) {
        return Mono.fromCallable(() -> repository.findById(id))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMap(optional -> optional.map(p -> Mono.just(convertirADTO(p))).orElseGet(Mono::empty));
    }

    // Obtener productos por categoría (Banano)
    public Flux<ProductoDTO> obtenerPorCategoria(String categoria) {
        return Mono.fromCallable(() -> repository.findByCategoriaIgnoreCase(categoria))
                .subscribeOn(Schedulers.boundedElastic())
                .flatMapMany(Flux::fromIterable)
                .map(this::convertirADTO);
    }

    // Guardar nuevo producto reactivamente
    public Mono<ProductoDTO> guardar(ProductoDTO dto) {
        return Mono.fromCallable(() -> {
                    ProductoBase entity = new ProductoBase(
                            dto.getNombre(),
                            dto.getCategoria(),
                            dto.getPrecioBase(),
                            dto.getStock(),
                            dto.getDescripcion()
                    );
                    return repository.save(entity);
                })
                .subscribeOn(Schedulers.boundedElastic())
                .map(this::convertirADTO);
    }

    // Método auxiliar para mapear de Entidad JPA a DTO
    private ProductoDTO convertirADTO(ProductoBase p) {
        return new ProductoDTO(
                p.getId(),
                p.getNombre(),
                p.getCategoria(),
                p.getPrecioBase(),
                p.getStock(),
                p.getDescripcion()
        );
    }
}