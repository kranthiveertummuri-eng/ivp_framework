package domain.web.pageobjects.overlays.salesforce;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Selenide.$$;

public class CanvasOverlay implements ICanvasOverlay {

    @Override
    public void closeCanvasError() {
        $$("h2").filter(Condition.exactText("Error"))
                .forEach(p -> p.closest(".modal-container")
                        .$$("button")
                        .find(Condition.exactText("OK"))
                        .execute(JavaScriptFunction.jsClick()));
        Selenide.refresh();
    }
}

