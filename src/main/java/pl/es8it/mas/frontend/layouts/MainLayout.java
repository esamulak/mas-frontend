package pl.es8it.mas.frontend.layouts;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Header;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.RouterLayout;

public class MainLayout extends VerticalLayout implements RouterLayout {

    private static final String APPLICATION_NAME = "Modular Automotive System";

    public MainLayout() {
        setSizeFull();
        setPadding(false);
        setSpacing(false);
        var applicationNameBand = new Header(new H1(APPLICATION_NAME));
        applicationNameBand.addClassName("application-name-band");
        applicationNameBand.setWidthFull();
        add(applicationNameBand);
    }
}
