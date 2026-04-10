package domain.web.featuresimpl.caseintake.study_arm;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeStudyArmManual_Impl implements Feature {

    private final String protocolId;
    private final String studyProductName;


    public EncodeStudyArmManual_Impl(String protocolId, String studyProductName) {
        this.protocolId = protocolId;
        this.studyProductName = studyProductName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickStudyEditIcon(protocolId);
        UnifiedPageFactory.getStudyOverlay()
                .selectStudyProduct(studyProductName)
                .addProduct()
                .clickSaveButton();
    }
}

