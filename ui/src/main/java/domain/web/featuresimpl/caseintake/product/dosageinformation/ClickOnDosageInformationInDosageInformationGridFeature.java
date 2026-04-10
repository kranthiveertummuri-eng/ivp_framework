package domain.web.featuresimpl.caseintake.product.dosageinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProdDosageFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickOnDosageInformationInDosageInformationGridFeature implements Feature {

    private final String dosageInformation;

    public ClickOnDosageInformationInDosageInformationGridFeature(String dosageInformation) {
        this.dosageInformation = dosageInformation;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickOnDosageInformationInGrid(dosageInformation);
    }
}
