package co.sqa.reto.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {
    public static final Target DEMO_IFRAME = Target.the("iframe del demo")
            .located(By.cssSelector(".demo-frame"));

    public static final Target DATE_INPUT = Target.the("campo de fecha")
            .located(By.id("datepicker"));

    public static final Target NEXT_MONTH = Target.the("botón Next")
            .located(By.cssSelector("a.ui-datepicker-next"));

    public static Target day(int number) {
        return Target.the("día " + number)
                .located(By.xpath("//table[contains(@class,'ui-datepicker-calendar')]//a[text()='" + number + "']"));
    }
}
