package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.ProductIndicationTooltips;
import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.RelatedList;

import java.util.List;

public class ELEM158606_Impl implements Feature {

    List<String> nfValues = List.of( NF.ASKU.getText(),NF.NASK.getText(),NF.UNK.getText());

    public ELEM158606_Impl() {

    }

    String product;

    public ELEM158606_Impl(String product) {
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(product)
                .clickNewProductIndication()
                .verifyIndicationAsReportedLabel()
                .verifyIndicationAsReportedMaxLength("250")
                .verifyToolTip(ProductIndicationTooltips.INDICATION_AS_REPORTED.getLabel(),
                        ProductIndicationTooltips.INDICATION_AS_REPORTED.getTootTip())
                .verifyIndicationMedDRALLTLabel()
                .verifyToolTip(ProductIndicationTooltips.INDICATION_MED_DRA_LLT.getLabel(),
                        ProductIndicationTooltips.INDICATION_MED_DRA_LLT.getTootTip())
                .verifyIndicationMedDRAPTLabel()
                .setIndicationAsReportedAndPressEnter(EventEncodingTerms.RASH)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .verifyIndicationAsReportedValue(EventEncodingTerms.RASH)
                .verifyIndicationMedDRALLTValue(EventEncodingTerms.RASH)
                .verifyIndicationMedDRAPTValue(EventEncodingTerms.RASH)
                .clickSaveAndNew()
                .verifyIndicationAsReportedValue("")
                .verifyIndicationMedDRALLTValue("")
                .verifyIndicationMedDRAPTValue("")

                .setIndicationAsReportedAndPressEnter(EventEncodingTerms.FEVER)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .verifyIndicationAsReportedValue(EventEncodingTerms.FEVER)
                .verifyIndicationMedDRALLTValue(EventEncodingTerms.FEVER)
                .verifyIndicationMedDRAPTValue(EventEncodingTerms.PYREXIA)
                .clickSave();



        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_AS_REPORTED, EventEncodingTerms.RASH,RelatedList.PRODUCT_INDICATION.getText());
        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_MED_DRA_LLT, EventEncodingTerms.RASH,RelatedList.PRODUCT_INDICATION.getText());
        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_MED_DRA_PT, EventEncodingTerms.RASH,RelatedList.PRODUCT_INDICATION.getText());


        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_AS_REPORTED, EventEncodingTerms.FEVER,RelatedList.PRODUCT_INDICATION.getText());
        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_MED_DRA_LLT, EventEncodingTerms.FEVER,RelatedList.PRODUCT_INDICATION.getText());
        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_MED_DRA_PT, EventEncodingTerms.PYREXIA,RelatedList.PRODUCT_INDICATION.getText());


        UnifiedPageFactory.getCaseProcessingComponents().verifyGridSortOrder(RelatedList.PRODUCT_INDICATION.getText(),
                List.of(UIStrings.INDICATION_AS_REPORTED, UIStrings.INDICATION_MED_DRA_LLT, UIStrings.INDICATION_MED_DRA_PT));


        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridDeleteIcon(UIStrings.INDICATION_AS_REPORTED, EventEncodingTerms.RASH);
        UnifiedPageFactory.getCaseProcessingComponents()
                .clickContinueButton();

        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridEditIcon(UIStrings.INDICATION_AS_REPORTED, EventEncodingTerms.FEVER);

        UnifiedPageFactory.getProductIndicationFullViewEditPage()
                .setIndicationAsReportedAndPressEnter(EventEncodingTerms.COLD)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .verifyIndicationAsReportedValue(EventEncodingTerms.COLD)
                .verifyIndicationMedDRALLTValue(EventEncodingTerms.COLD)
                .verifyIndicationMedDRAPTValue(EventEncodingTerms.NASOPHARYNGITIS)
                .clickSave();

        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.INDICATION_AS_REPORTED, EventEncodingTerms.COLD);


        UnifiedPageFactory.getProductIndicationFullView()
                .verifyProductIndication(EventEncodingTerms.COLD)
                .verifyProdIndicationMedDRALLT(EventEncodingTerms.COLD)
                .verifyProdIndicationMedDRAPT(EventEncodingTerms.NASOPHARYNGITIS)
                .clickOnProductIndicationEditButton();

        UnifiedPageFactory.getProductIndicationFullViewEditPage()
                .verifyIndicationAsReportedNFValue(nfValues)
                .selectNFIndicationAsReportedValue(NF.NASK.getText())
                .clickSave();

        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.INDICATION_AS_REPORTED,NF.NASK.getText(),RelatedList.PRODUCT_INDICATION.getText());


        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyBlankGridTextValue(UIStrings.INDICATION_MED_DRA_LLT,RelatedList.PRODUCT_INDICATION.getText());


        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyBlankGridTextValue(UIStrings.INDICATION_MED_DRA_PT,RelatedList.PRODUCT_INDICATION.getText());

        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.INDICATION_AS_REPORTED,NF.NASK.getText());

        UnifiedPageFactory.getProductIndicationFullView()
                .verifyProductIndicationNFValue(NF.NASK.getText())
                .verifyProdIndicationMedDRALLT("")
                .verifyProdIndicationMedDRAPT("");


    }
}
