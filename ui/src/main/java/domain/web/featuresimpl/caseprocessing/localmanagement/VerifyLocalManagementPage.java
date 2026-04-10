package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.constans.UIStrings;
import data.models.caseprocessing.LocalPackageModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ILocalManagementPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.GridComponent;

import java.util.List;

public class VerifyLocalManagementPage implements Feature {

    private final String gridName;
    private LocalPackageModel localPackageModel;

    public VerifyLocalManagementPage(String gridName, LocalPackageModel localPackageModel) {
        this.gridName = gridName;
        this.localPackageModel = localPackageModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        ILocalManagementPage page = UnifiedPageFactory.getLocalManagementPage();
        page.verifyLocalPackageColumns(gridName, getExpectedColumns());
        page.verifyCSRLocalID(gridName, localPackageModel.getCountry(), localPackageModel.getCsrLocalID());
        page.verifyCountry(gridName,  localPackageModel.getCountry(), localPackageModel.getCountry());
        page.verifyStatus(gridName,  localPackageModel.getCountry(), localPackageModel.getStatus());
        page.verifyOwner(gridName,  localPackageModel.getCountry(), localPackageModel.getOwner());

        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();
    }

    private List<String> getExpectedColumns() {
        return List.of(
                UIStrings.CSR_LOCAL_ID2,
                UIStrings.CASE_VERSION,
                UIStrings.COUNTRY,
                UIStrings.STATUS,
                UIStrings.OWNER);
    }
}
