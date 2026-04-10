package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

public class ELEM131757_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        // Adding patient
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .setInitial("Mr")
                .setDateOfBirth("18700914")
                .setWeight("700", "Kg")
                .setHeight("300", "cm")
                .clickSaveButton();

        // Adding event
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReported("test")
                .searchOutcome(UIStrings.FATAL)
                .clickResultsinDeathCB()
                .clickCausedProlongedHospitalizationCB()
                .clickOnSaveButton();



        // Adding death details
        UnifiedPageFactory.getCaseDetailsPage().clickPatientEditIcon("Mr")
                .expandDeathDetailsSection().setDateOfBirth("18700910").clickSaveButton();

        // adding hospitalization date details
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid("test");
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .getEventHospitalizationComponent().clickNewButton();
        CaseIntakePageFactory.getEventHospitalizationOverlay().fillStartDate("18700909")
                .fillEndDate("18700910").save();
        CaseProcessingPageFactory.getCaseProcessingComponents().closeAllCaseTabs();


        // Verifying warnings in patient screen
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid("Mr").verifyCaseErrorDVCCount(0);



    }
}
