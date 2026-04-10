package domain.web.featuresimpl.caseintake.product.dosageinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.DosageComponentModel;

public class CreateDosageInformationFeature implements Feature {

    private final DosageComponentModel dosageModel;

    public CreateDosageInformationFeature(DosageComponentModel dosageModel) {
        this.dosageModel = dosageModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickNewDosageInformation()
                .fillDosageInformationFields(dosageModel)
                .clickProdDosageSaveButton();
    }

}
