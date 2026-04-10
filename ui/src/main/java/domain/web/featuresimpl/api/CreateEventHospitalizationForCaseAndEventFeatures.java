package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import data.models.caseintake.EventHospitalizationComponentModel;

public class CreateEventHospitalizationForCaseAndEventFeatures implements Feature {
    private final String caseId;
    private final String eventId;
    private final EventHospitalizationComponentModel eventHospitalizationModel;

    public CreateEventHospitalizationForCaseAndEventFeatures(String caseId, String eventId, EventHospitalizationComponentModel eventHospitalizationModel) {
        this.caseId = caseId;
        this.eventId = eventId;
        this.eventHospitalizationModel = eventHospitalizationModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createEventHospitalizationForEvent(caseId, eventId, eventHospitalizationModel);
    }
}

