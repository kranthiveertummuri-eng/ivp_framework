package domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.BatchInformationComponentModel;

import java.util.Objects;

public class EditBatchInformationFeature implements Feature {

    private final BatchInformationComponentModel batchInformationModel;

    public EditBatchInformationFeature(BatchInformationComponentModel batchInformationModel) {
        this.batchInformationModel = batchInformationModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String batchName = Objects.nonNull(batchInformationModel.getBatchLotNumber()) ? batchInformationModel.getBatchLotNumber() : "";

        UnifiedPageFactory.getProdDosageFullViewPage()
                .clickBatchInformationEditIcon(batchName)
                .enterExpDate(batchInformationModel.getExpirationDate())
                .clickBatchInformationSaveButton();
    }

}
