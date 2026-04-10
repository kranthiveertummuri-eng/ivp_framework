package domain.web.featuresimpl.caseintake.study;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeStudyManual_Impl implements Feature {

    private final String protocolId;
    private final String studyArmName;
    private final String studyProductName;


    public EncodeStudyManual_Impl(String protocolId, String studyArmName, String studyProductName) {
        this.protocolId = protocolId;
        this.studyArmName = studyArmName;
        this.studyProductName = studyProductName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewStudy()
                .fillProtocolID(protocolId)
                .clickStudyBrowser()
                .clickSearchButton()
                .selectStudyByStudyArmName(studyArmName)
                .clickStudyBrowserSelectionBtn()
                .selectStudyProduct(studyProductName)
                .addProduct()
                .clickSaveButton();
    }
}

