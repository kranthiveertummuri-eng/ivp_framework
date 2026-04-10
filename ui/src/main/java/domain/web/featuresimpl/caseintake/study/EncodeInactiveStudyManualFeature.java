package domain.web.featuresimpl.caseintake.study;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeInactiveStudyManualFeature implements Feature {

    private final String protocolId;
    private final String studyArmName;
    private final String productName;

    public EncodeInactiveStudyManualFeature(String protocolId, String studyArmName, String productName) {
        this.protocolId = protocolId;
        this.studyArmName = studyArmName;
        this.productName = productName;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewStudy()
                .clickStudyBrowser()
                .enterProtocolInBrowser(protocolId)
                .clickInactiveStudiesToggleOn()
                .clickSearchButton()
                .selectStudyByStudyArmName(studyArmName)
                .clickStudyBrowserSelectionBtn()
                .selectStudyProductCheckBoxByProductName(productName)
                .addProduct()
                .clickSaveButton();
    }
}

