package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.dto.LocalProductVaccineBooleanDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalProductVaccineFieldsEnabledFeature implements Feature {
    private final String productNameAsReported;
    private final String productName;
    private final LocalProductVaccineBooleanDto localProductVaccineBooleanDto;

    public VerifyLocalProductVaccineFieldsEnabledFeature(String productNameAsReported, String productName, LocalProductVaccineBooleanDto localProductVaccineBooleanDto) {
        this.productNameAsReported = productNameAsReported;
        this.productName = productName;
        this.localProductVaccineBooleanDto = localProductVaccineBooleanDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .clickLocalProductGridLink(productNameAsReported)
                .clickOnVaccineEditInGrid(productName)
                .verifyIfFieldsAreEnabled(localProductVaccineBooleanDto)
                .clickCancelButton();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }

}
