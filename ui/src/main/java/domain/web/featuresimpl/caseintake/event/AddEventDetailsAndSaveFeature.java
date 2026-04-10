package domain.web.featuresimpl.caseintake.event;

import data.models.caseintake.EventComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IEventFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;
import java.util.Optional;

import static domain.web.pageobjects.pages.CaseProcessingPageFactory.getCaseDetailsPage;

public class AddEventDetailsAndSaveFeature implements Feature {

    private EventComponentModel eventComponentModel;

    public AddEventDetailsAndSaveFeature(EventComponentModel eventComponentModel) {
        this.eventComponentModel = eventComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        IEventFullViewEdit iEventFullViewEdit = getCaseDetailsPage().clickNewEvent();


        if (!Objects.isNull(eventComponentModel.getOutcome()))
            iEventFullViewEdit.searchOutcome(eventComponentModel.getOutcome().getLabelLocalized());
        if (eventComponentModel.getResultsInDeath() != null)
            iEventFullViewEdit.clickResultsinDeathCB();
        if (eventComponentModel.getCausedProlongedHospitalization() != null)
            iEventFullViewEdit.clickCausedProlongedHospitalizationCB();
        if (eventComponentModel.getLifeThreatening() != null)
            iEventFullViewEdit.clickCausedProlongedHospitalizationCB();
        if (Optional.ofNullable(eventComponentModel.getEventAsReported()).isPresent()) {
            if (!Objects.isNull(eventComponentModel.getResultsInDeath()))
                iEventFullViewEdit.clickResultsinDeathCB();
            if (!Objects.isNull(eventComponentModel.getEventAsReported())) {
                iEventFullViewEdit.setEventAsReportedAndPressEnter(eventComponentModel.getEventAsReported());
                iEventFullViewEdit.verifyEncodedSuccessfullyMessageAndClickClose();
            }

            if (!Objects.isNull(eventComponentModel.getStartDateDateNF())) {
                iEventFullViewEdit.selectStartDateNFValue(eventComponentModel.getStartDateDateNF());
            }

            if (!Objects.isNull(eventComponentModel.getEndDateDateNF())) {
                iEventFullViewEdit.selectEndDateNFValue(eventComponentModel.getEndDateDateNF());
            }


            iEventFullViewEdit.clickOnSaveButton();
        }
    }
}
