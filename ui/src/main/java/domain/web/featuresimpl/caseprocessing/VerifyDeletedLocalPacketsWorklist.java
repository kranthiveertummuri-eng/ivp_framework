package domain.web.featuresimpl.caseprocessing;

import data.constans.UIStrings;
import data.picklists.Justification;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyDeletedLocalPacketsWorklist implements Feature {

    private final String csrLocalId;
    private final Boolean packetShouldBeDeleted;

    public VerifyDeletedLocalPacketsWorklist(String csrLocalId, Boolean packetShouldBeDeleted) {
        this.csrLocalId = csrLocalId;
        this.packetShouldBeDeleted = packetShouldBeDeleted;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .navigateToLocalCaseItemsPage();
        UnifiedPageFactory.getNavigationMenu()
                .openCSRLocalItem()
                .selectWorklist("Deleted Local Packets")
                .verifyIfCaseCanBeFoundInCurrentWorklist(csrLocalId, packetShouldBeDeleted);
    }
}
