package co.sqa.reto.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import co.sqa.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.waits.WaitUntil;


import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SwitchToDemoIframe implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // 1) Asegurar que el iframe esté presente
                WaitUntil.the(DatepickerPage.DEMO_IFRAME, isPresent()).forNoMoreThan(8).seconds(),
                // 2) Cambiar el contexto al iframe (resolviendo el Target a WebElement)
                Switch.toFrame(DatepickerPage.DEMO_IFRAME.resolveFor(actor)),
                // 3) Confirmar que el input del Datepicker es visible dentro del iframe
                WaitUntil.the(DatepickerPage.DATE_INPUT, isVisible()).forNoMoreThan(8).seconds()
        );
    }

    public static Task now() { return new SwitchToDemoIframe(); }
}

