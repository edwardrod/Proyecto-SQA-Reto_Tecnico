package co.sqa.reto.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Value;
import co.sqa.reto.ui.DatepickerPage;

public class InputValue {
    public static Question<String> ofDatepicker() {
        return Value.of(DatepickerPage.DATE_INPUT);
    }
}
