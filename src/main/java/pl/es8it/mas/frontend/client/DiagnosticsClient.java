package pl.es8it.mas.frontend.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import pl.es8it.mas.contract.diagnostics.dto.IgnitionResponseDTO;

import static pl.es8it.mas.contract.diagnostics.DiagnosticsApi.PATH_GET_IGNITION_STATUS;

@Component
public class DiagnosticsClient {

    private final RestClient restClient;

    public DiagnosticsClient(@Value("${mas.diagnostics-service.url}") String diagnosticsServiceUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(diagnosticsServiceUrl)
                .build();
    }

    public IgnitionResponseDTO getIgnitionStatus() {
        return restClient.get()
                .uri(PATH_GET_IGNITION_STATUS)
                .retrieve()
                .body(IgnitionResponseDTO.class);
    }
}
