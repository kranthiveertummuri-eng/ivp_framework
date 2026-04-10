package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.models.caseprocessing.LocalProductVaccineModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Map;

public class VerifyLocalProductVaccineAllFields implements Feature {
    private final String productNameAsReported;
    private final String productName;
    private final LocalProductVaccineModel localProductVaccineModel;

    public VerifyLocalProductVaccineAllFields(String productNameAsReported, String productName, LocalProductVaccineModel localProductVaccineModel) {
        this.productNameAsReported = productNameAsReported;
        this.productName = productName;
        this.localProductVaccineModel = localProductVaccineModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickLocalProductGridLink(productNameAsReported)
                .clickOnVaccineInGrid(productName)
                .verifyAllFields(localProductVaccineModel);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI()
                .closeActiveSubtabForCI();
    }

}
