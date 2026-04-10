package domain.web.featuresimpl.caseintake.patient;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.picklists.GenderIdentificationPicklist;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;


public class VerifyGenderIdentificationValue_Impl implements Feature {

    public VerifyGenderIdentificationValue_Impl(String patientInitials, String genderIdentificationValue) {
        this.patientInitials = patientInitials;
        this.genderIdentificationValue = genderIdentificationValue;
    }

    private String patientInitials;
    private String genderIdentificationValue;

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(patientInitials)
                .verifyGenderIdentificationValue(genderIdentificationValue);
    }
}
