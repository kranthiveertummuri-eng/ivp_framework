package domain.web.featuresimpl.api;

import data.models.caseintake.PatientComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class UpdatePatient implements Feature {
    private final PatientComponentModel rpatientComponentModel;

    public UpdatePatient(PatientComponentModel rpatientComponentModel) {
        this.rpatientComponentModel = rpatientComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIUpdate()
                .updatePatient(rpatientComponentModel);
    }
}
