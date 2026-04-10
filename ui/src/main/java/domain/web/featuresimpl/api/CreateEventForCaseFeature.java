package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import data.models.caseintake.EventComponentModel;

public class CreateEventForCaseFeature implements Feature {
    private final String caseId;
    private final EventComponentModel eventModel;

    public CreateEventForCaseFeature(String caseId, EventComponentModel eventModel) {
        this.caseId = caseId;
        this.eventModel = eventModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert().createEventForCase(caseId, eventModel);

    }
}
