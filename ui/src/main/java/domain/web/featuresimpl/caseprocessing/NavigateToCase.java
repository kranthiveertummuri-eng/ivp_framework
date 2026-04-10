package domain.web.featuresimpl.caseprocessing;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import lombok.extern.java.Log;

import java.util.Objects;

@Log
public class NavigateToCase implements Feature {

    private final String caseId;
    private Boolean assignToSelf;

    public NavigateToCase(String caseId) {
        this.caseId = caseId;
    }

    public NavigateToCase(String caseId, boolean assignToSelf) {
        this.caseId = caseId;
        this.assignToSelf = assignToSelf;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeAllTabs();
        if (!Objects.nonNull(assignToSelf) || assignToSelf) {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .navigateToCaseByIdAndAssignToSelf(caseId);
        } else {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .navigateToCaseById(caseId);
        }
        UnifiedPageFactory.getCaseDetailsPage()
                .waitUntilLoaded();
    }

}