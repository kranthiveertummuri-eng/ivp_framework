package domain.web.featuresimpl.whole_test.beryllium.meddra;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class ELEM_46989_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter("Fever")
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .clickOnSaveButton()
                .clickOnEventInGrid("Fever")
                .verifyEventasReported("Fever")
                .verifyEventMedDRASOC("General disorders and administration site conditions")
                .verifyEventMedDRAHLGT("Body temperature conditions")
                .verifyEventMedDRAHLT("Febrile disorders")
                .verifyEventMedDRAPT("Pyrexia")
                .verifyEventMedDRALLT("Fever");

    }

}
