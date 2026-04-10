package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;

@Log
public class NavigateToCaseFeature implements Feature {

    private final String caseId;

    public NavigateToCaseFeature(String caseId) {
        this.caseId = caseId;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToCaseById(caseId)
                .waitUntilLoaded();
    }

}