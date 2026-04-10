package domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IBatchInformationFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class ClickOnBatchInformationInBatchInformationGridFeature implements Feature {

    private final String batchLotNumber;

    public ClickOnBatchInformationInBatchInformationGridFeature(String batchLotNumber) {
        this.batchLotNumber = batchLotNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IBatchInformationFullView batchInformationFullView = UnifiedPageFactory.getProdDosageFullViewPage()
                .clickOnBatchInformationInGrid(batchLotNumber);
    }

}
