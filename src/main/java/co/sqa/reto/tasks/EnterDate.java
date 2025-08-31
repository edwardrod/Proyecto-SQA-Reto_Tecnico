package co.sqa.reto.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import co.sqa.reto.ui.DatepickerPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class EnterDate {
    public static Task value(String date) {
        return Task.where("Ingresar la fecha '" + date + "' en el datepicker",
                WaitUntil.the(DatepickerPage.DATE_INPUT, isClickable()).forNoMoreThan(8).seconds(),
                Enter.theValue(date).into(DatepickerPage.DATE_INPUT)
        );
    }
}