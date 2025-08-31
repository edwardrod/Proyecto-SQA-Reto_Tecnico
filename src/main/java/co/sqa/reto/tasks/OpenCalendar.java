package co.sqa.reto.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import co.sqa.reto.ui.DatepickerPage;

public class OpenCalendar {
    public static Task onTheInput() {
        return Task.where("Abrir calendario", Click.on(DatepickerPage.DATE_INPUT));
    }
}
