package domain.web.featuresimpl.caseprocessing.patient;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;


public class CreatePatientRecordToCaseWithEmptyDetailsWithAPI_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createParentForCase(TestContext.getCaseId(), "");
        Selenide.refresh();
    }
}
