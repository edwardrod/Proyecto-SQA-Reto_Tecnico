package co.sqa.reto.questions;

import net.serenitybdd.screenplay.Question;
import co.sqa.reto.ui.DatepickerPage;
import net.serenitybdd.screenplay.questions.Attribute;

public class IsReadOnly {
    public static Question<Boolean> forDatepicker() {
        return actor -> {
            String ro = Attribute.of(DatepickerPage.DATE_INPUT)
                    .named("readonly")
                    .answeredBy(actor);
            System.out.println("readonly attribute: " + ro);
            return ro != null && !ro.isEmpty();
        };
    }
}
