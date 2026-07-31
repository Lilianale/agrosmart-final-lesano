package ec.edu.espe.agrosmart.controller;

import ec.edu.espe.agrosmart.service.IaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/ia")
public class IaController {

    private final IaService iaService;

    public IaController(IaService iaService) {
        this.iaService = iaService;
    }

    // GET /api/ia/recomendacion -> Genera propuesta comercial para Supermercados Mayoristas
    @GetMapping("/recomendacion")
    public Mono<String> obtenerRecomendacion() {
        return iaService.generarRecomendacionMayorista();
    }
}