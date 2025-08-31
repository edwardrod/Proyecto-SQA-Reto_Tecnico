package co.sqa.reto.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import co.sqa.reto.ui.DatepickerPage;

public class SelectDay {
    public static Task number(int day) {
        return Task.where("Seleccionar el día " + day, Click.on(DatepickerPage.day(day)));
    }
}
