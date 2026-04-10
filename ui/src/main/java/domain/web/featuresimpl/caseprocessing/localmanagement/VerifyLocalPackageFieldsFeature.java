package domain.web.featuresimpl.caseprocessing.localmanagement;

import data.models.caseprocessing.LocalPackageModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyLocalPackageFieldsFeature implements Feature {

    private final LocalPackageModel localPackageModel;

    public VerifyLocalPackageFieldsFeature(LocalPackageModel localPackageModel) {

        this.localPackageModel = localPackageModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .verifyAllFields(localPackageModel);
    }
}
