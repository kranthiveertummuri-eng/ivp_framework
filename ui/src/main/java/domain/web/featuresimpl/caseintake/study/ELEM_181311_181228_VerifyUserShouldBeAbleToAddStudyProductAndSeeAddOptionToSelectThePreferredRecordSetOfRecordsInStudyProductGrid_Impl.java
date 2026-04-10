package domain.web.featuresimpl.caseintake.study;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_181311_181228_VerifyUserShouldBeAbleToAddStudyProductAndSeeAddOptionToSelectThePreferredRecordSetOfRecordsInStudyProductGrid_Impl implements Feature {

    private final String protocolId;
    private final String studyArmName;
    private final List<String> productsToAdd;

    public ELEM_181311_181228_VerifyUserShouldBeAbleToAddStudyProductAndSeeAddOptionToSelectThePreferredRecordSetOfRecordsInStudyProductGrid_Impl(String protocolId, String studyArmName, List<String> productsToAdd) {
        this.protocolId = protocolId;
        this.studyArmName = studyArmName;
        this.productsToAdd = productsToAdd;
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
                .selectStudyProducts(productsToAdd)
                .verifyAddButtonIsEnabled()
                .addProduct()
                .verifyIfStudyProductAreInSelectedGrid(productsToAdd);

    }

}
