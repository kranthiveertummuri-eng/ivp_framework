package domain.web.featuresimpl.caseprocessing.patient;

import com.codeborne.selenide.Selenide;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;


public class AddPatientRecordWithEmptyDetails_Impl implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .clickSaveButton();
    }
}
