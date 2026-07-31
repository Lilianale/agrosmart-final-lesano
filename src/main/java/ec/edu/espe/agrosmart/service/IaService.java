package ec.edu.espe.agrosmart.service;

import dev.langchain4j.model.chat.ChatLanguageModel;
import ec.edu.espe.agrosmart.dto.ProductoDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.List;

@Service
public class IaService {

    private final ChatLanguageModel chatLanguageModel;
    private final ProductoService productoService;

    public IaService(ChatLanguageModel chatLanguageModel, ProductoService productoService) {
        this.chatLanguageModel = chatLanguageModel;
        this.productoService = productoService;
    }

    public Mono<String> generarRecomendacionMayorista() {
        return productoService.obtenerPorCategoria("Banano")
                .collectList()
                .map(this::construirPrompt)
                .flatMap(prompt -> Mono.fromCallable(() -> chatLanguageModel.generate(prompt))
                        .subscribeOn(Schedulers.boundedElastic()));
    }

    private String construirPrompt(List<ProductoDTO> productos) {
        StringBuilder sb = new StringBuilder();
        sb.append("Actúa como un experto en comercialización agrícola especializado en exportación y distribución.\n");
        sb.append("Genera una propuesta comercial persuasiva dirigida a **supermercados mayoristas**.\n");
        sb.append("Analiza el catálogo actual de la categoría Banano e incluye recomendaciones de compra por volumen y logística.\n\n");
        sb.append("Catálogo disponible:\n");

        for (ProductoDTO p : productos) {
            sb.append(String.format("- %s: $%.2f USD | Stock: %d unidades. Descripción: %s\n",
                    p.getNombre(), p.getPrecioBase(), p.getStock(), p.getDescripcion()));
        }

        sb.append("\nEntrega un informe estructurado con 3 puntos clave: ");
        sb.append("1. Oportunidad de mercado para mayoristas, ");
        sb.append("2. Estrategia de precio y volumen, ");
        sb.append("3. Recomendación logística de almacenamiento.");

        return sb.toString();
    }
}