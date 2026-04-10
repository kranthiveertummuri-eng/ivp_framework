package domain.web.featuresimpl.caseintake.product.dosageinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.DosageComponentModel;

public class EditDosageInformationFeature implements Feature {

    private final DosageComponentModel dosageModel;

    public EditDosageInformationFeature(DosageComponentModel dosageModel) {
        this.dosageModel = dosageModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickDosageInformationEditIcon("")
                .fillDosageInformationFields(dosageModel)
                .clickProdDosageSaveButton();
    }

}
