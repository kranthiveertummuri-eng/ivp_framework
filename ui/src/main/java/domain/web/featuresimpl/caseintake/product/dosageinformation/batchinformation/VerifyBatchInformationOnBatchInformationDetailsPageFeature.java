package domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IBatchInformationFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.BatchInformationComponentModel;

import java.util.Objects;

public class VerifyBatchInformationOnBatchInformationDetailsPageFeature implements Feature {

    private final BatchInformationComponentModel batchInformationModel;

    public VerifyBatchInformationOnBatchInformationDetailsPageFeature(BatchInformationComponentModel batchInformationModel) {
        this.batchInformationModel = batchInformationModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        String batchName = Objects.nonNull(batchInformationModel.getBatchLotNumber()) ? batchInformationModel.getBatchLotNumber() : "";

        IBatchInformationFullView batchInformationFullView = UnifiedPageFactory.getProdDosageFullViewPage()
                .clickOnBatchInformationInGrid(batchName);

        if (Objects.nonNull(batchInformationModel.getExpirationDate())) {
            batchInformationFullView.verifyExpirationDate(batchInformationModel.getExpirationDate());
        }

        if(Objects.nonNull(batchInformationModel.getBatchLotNumber())){
            batchInformationFullView.verifyBatchLotNumber(batchInformationModel.getBatchLotNumber());
        }
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }

}
