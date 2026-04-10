package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class CreateParentForCaseFeature implements Feature {
    private final String caseId;
    private final String initials;

    public CreateParentForCaseFeature(String caseId, String initials) {
        this.caseId = caseId;
        this.initials = initials;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIInsert()
                .createParentForCase(caseId, initials);
    }
}