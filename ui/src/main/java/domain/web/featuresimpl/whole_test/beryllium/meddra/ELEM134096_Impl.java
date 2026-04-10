package domain.web.featuresimpl.whole_test.beryllium.meddra;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

public class ELEM134096_Impl implements Feature {
    private final String eventAsReported;
    private final String eventMedDraSOC;
    private final String eventMedDraHLGT;
    private final String eventMedDraHLT;
    private final String eventMedDraLLT;
    private final String eventMedDraPT;

    public ELEM134096_Impl(String eventAsReported, String eventMedDraSOC,
                           String eventMedDraHLGT, String eventMedDraHLT,
                           String eventMedDraLLT, String eventMedDraPT) {
        this.eventAsReported = eventAsReported;
        this.eventMedDraSOC = eventMedDraSOC;
        this.eventMedDraHLGT = eventMedDraHLGT;
        this.eventMedDraHLT = eventMedDraHLT;
        this.eventMedDraLLT = eventMedDraLLT;
        this.eventMedDraPT = eventMedDraPT;

    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReported(eventAsReported)
                .clickOnSaveButton()
                .clickOnEventInGrid(eventAsReported)
                .verifyEventasReported(eventAsReported)
                .verifyEventMedDRASOC(eventMedDraSOC)
                .verifyEventMedDRAHLGT(eventMedDraHLGT)
                .verifyEventMedDRAHLT(eventMedDraHLT)
                .verifyEventMedDRALLT(eventMedDraLLT)
                .verifyEventMedDRAPT(eventMedDraPT);
    }
}

