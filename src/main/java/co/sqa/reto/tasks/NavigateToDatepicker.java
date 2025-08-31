package co.sqa.reto.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class NavigateToDatepicker {

    private static final String URL = "https://jqueryui.com/datepicker/";

    public static Task open() {
        return Task.where("{0} abre la página de Datepicker",
                Open.url(URL)
        );
    }
}
