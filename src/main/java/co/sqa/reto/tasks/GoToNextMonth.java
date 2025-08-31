package co.sqa.reto.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import co.sqa.reto.ui.DatepickerPage;

public class GoToNextMonth {
    public static Task click() {
        return Task.where("Ir al próximo mes", Click.on(DatepickerPage.NEXT_MONTH));
    }
}
