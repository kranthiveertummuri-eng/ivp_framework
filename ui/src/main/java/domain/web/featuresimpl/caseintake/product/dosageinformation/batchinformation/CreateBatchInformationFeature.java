package domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IBatchInformationFullView;
import domain.web.page_objects_unified.pages.IBatchInformationFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.BatchInformationComponentModel;

import java.util.Objects;

public class CreateBatchInformationFeature implements Feature {

    private final BatchInformationComponentModel batchInformationModel;
    private IBatchInformationFullViewEdit batchInformation;

    public CreateBatchInformationFeature(BatchInformationComponentModel batchInformationModel) {
        this.batchInformationModel = batchInformationModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        batchInformation = UnifiedPageFactory.getProdDosageFullViewPage()
                .clickNewBatchInformation();

        if(Objects.nonNull(batchInformationModel.getBatchLotNumber())){
            batchInformation.enterBatchLotNumber(batchInformationModel.getBatchLotNumber());
        }
        if(Objects.nonNull(batchInformationModel.getExpirationDate())){
            batchInformation.enterExpDate(batchInformationModel.getExpirationDate());
        }

        batchInformation.clickBatchInformationSaveButton();
    }

}
