package domain.web.featuresimpl.caseintake.event;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.EventComponentModel;

public class VerifyEventOnEventDetailsPage_Impl implements Feature {

    private final EventComponentModel eventModel;

    public VerifyEventOnEventDetailsPage_Impl(EventComponentModel eventModel) {
        this.eventModel = eventModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(eventModel.getEventAsReported())
                .verifyEventMedDRASOC(eventModel.getMedDraSOC())
                .verifyEventMedDRAHLGT(eventModel.getMedDraHLGT())
                .verifyEventMedDRAHLT(eventModel.getMedDraHLT())
                .verifyEventMedDRALLT(eventModel.getMedDraLLT())
                .verifyEventMedDRAPT(eventModel.getMedDraPT());
    }
}
