package pl.es8it.mas.frontend.pages;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientResponseException;
import pl.es8it.mas.contract.core.dto.ErrorResponseDTO;
import pl.es8it.mas.contract.diagnostics.dto.IgnitionStatusDTO;
import pl.es8it.mas.frontend.client.DiagnosticsClient;
import pl.es8it.mas.frontend.layouts.MainLayout;

@Route(value = "", layout = MainLayout.class)
public class DiagnosticsPage extends VerticalLayout {

    private static final String DIAGNOSTICS_SERVICE_UNAVAILABLE = "Diagnostics service is unavailable";
    private static final String UNKNOWN_IGNITION_STATUS = "UNKNOWN";

    private final DiagnosticsClient diagnosticsClient;
    private final H3 ignitionStatus = new H3();

    public DiagnosticsPage(DiagnosticsClient diagnosticsClient) {
        this.diagnosticsClient = diagnosticsClient;
        addClassName("diagnostics-page");
        setSizeFull();
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        add(new H2("Ignition status"), ignitionStatus);
        showIgnition();
    }

    private void showIgnition() {
        try {
            var status = diagnosticsClient.getIgnitionStatus().getStatus();
            ignitionStatus.setText(status.getValue());
            ignitionStatus.setClassName("ignition-on", status == IgnitionStatusDTO.ON);
            ignitionStatus.setClassName("ignition-off", status == IgnitionStatusDTO.OFF);
        } catch (RestClientResponseException exception) {
            showError(exception.getResponseBodyAs(ErrorResponseDTO.class).getErrorMessage());
        } catch (ResourceAccessException exception) {
            showError(DIAGNOSTICS_SERVICE_UNAVAILABLE);
        }
    }

    private void showError(String message) {
        ignitionStatus.setText(UNKNOWN_IGNITION_STATUS);
        var dialog = new Dialog();
        dialog.addClassName("error-popup");
        dialog.setHeaderTitle("Error");
        dialog.add(new Span(message));
        dialog.getFooter().add(new Button("Close", event -> dialog.close()));
        dialog.open();
    }
}
