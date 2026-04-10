package domain.web.featuresimpl.caseintake.nullflavor;

import data.enums.caseintake.EventEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;

import static data.constans.UIStrings.CLICK_TO_VIEW;
import static data.enums.caseintake.EventEncodingTerms.FEVER;

public class VerifyFieldsForNFAutomation_Impl implements Feature {

    private String nfValue;

    public VerifyFieldsForNFAutomation_Impl(String nfValue,String event, String product) {
        this.event = event;
        this.product = product;
        this.nfValue = nfValue;
    }

    private String event;
    private String product;


    @Override
    public void init() {
    }
    @Override
    public void execute() {



        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(CLICK_TO_VIEW)
                .verifyGenderNFValue(nfValue)
                .expandDeathDetailsSection()
                .verifyDateOfDeathNFValue(nfValue)
                .verifyWasAnAutopsyPerformedNFValue(nfValue);

        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnEventInGrid(event)
                .verifyStartDateNFValue(nfValue)
                .verifyEndDateNFValue(nfValue);

        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(product)
                .clickOnDosageInformationInGrid(nfValue)
                .verifyStartDateNFValue(nfValue)
                .verifyEndDateNFValue(nfValue)
                .verifyRouteAdministrationNF(nfValue)
                .clickOnBatchInformationInGrid(nfValue)
                .verifyBatchLotNumberNullFlavor(nfValue);

        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();


        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(product)
                .clickOnIndicationInGrid(nfValue)
                .verifyProductIndicationNFValue(nfValue);
    }
}

