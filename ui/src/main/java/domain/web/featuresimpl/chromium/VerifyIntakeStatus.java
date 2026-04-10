package domain.web.featuresimpl.chromium;
import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import utils.JavaScriptFunction;

import static domain.web.pageobjects.pages.CaseIntakePageFactory.getIntakeScreenPage;

public class VerifyIntakeStatus implements Feature {

    private final String status;
   

    public VerifyIntakeStatus(String status) {
        this.status = status;
        
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        Selenide.refresh();
        JavaScriptFunction.waitForPageLoadNew();
        getIntakeScreenPage().verifyIntakeStatus(status);
    }
}
