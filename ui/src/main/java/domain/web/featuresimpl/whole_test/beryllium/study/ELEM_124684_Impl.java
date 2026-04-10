package domain.web.featuresimpl.whole_test.beryllium.study;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

public class ELEM_124684_Impl implements Feature {

    private final String studyName = "WNDG002";
    private final String suspectProductNameAsReported = "Marmite US";
    private final String suspectProductName = "Marvellous Marmite";
    private final String nonBlindedProductName = "ABC-001";
    private final String productIdentifier = "Non-Study Product";
    private final String productIndication = "Cutaneous small vessel vasculitis";
    private final String dosageStartDate = "20-MAR-2021";
    private final String dosageEndDate = "19-FEB-2022";

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .verifyStudyEncoding(studyName, true)
                .verifyProductEncoding(suspectProductNameAsReported, true)
                .verifyProductIdentifierInProductsGrid(suspectProductNameAsReported, productIdentifier)
                .verifyProductEncoding(nonBlindedProductName, false)
                .verifyProductIdentifierInProductsGrid(nonBlindedProductName, productIdentifier)
                .verifyEventProductAssessmentGridContainsItem(suspectProductName)
                .clickOnProductInGrid(suspectProductNameAsReported)
                .verifyThatProductIndicationGridContainsItem(productIndication)
                .verifyThatDosageInformationGridContainsItem(dosageStartDate)
                .verifyThatDosageInformationGridContainsItem(dosageEndDate);
    }

}
