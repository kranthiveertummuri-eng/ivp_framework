package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.LinkedHashMap;
import java.util.Map;

import static data.constans.UIStrings.NON_COMPANY_SUSPECT;
import static data.picklists.EPAListednessDataSheet.*;
import static data.picklists.Listedness.*;

public class ELEM158704_Impl implements Feature {

    Map<String, String> feverDatasheetAndListednessValue = new LinkedHashMap<>();
    Map<String, String> testDatasheetAndListednessValue = new LinkedHashMap<>();


    @Override
    public void init() {


        feverDatasheetAndListednessValue.put(WONDER_DRUG_CORE.getValue(), LISTED.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_INVESTIGATIVE.getValue(), UNLISTED.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_MARKETED.getValue(), SELECT_AN_OPTION.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_FRANCE.getValue(), SELECT_AN_OPTION.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_CANADIAN_MONOGRAPH.getValue(), UNASSESSED.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_SPAIN.getValue(), SELECT_AN_OPTION.getValue());


        testDatasheetAndListednessValue.put(WONDER_DRUG_CORE.getValue(), UNLISTED.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_INVESTIGATIVE.getValue(), UNLISTED.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_MARKETED.getValue(), SELECT_AN_OPTION.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_FRANCE.getValue(), SELECT_AN_OPTION.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_CANADIAN_MONOGRAPH.getValue(), UNASSESSED.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_SPAIN.getValue(), SELECT_AN_OPTION.getValue());


        /*feverDatasheetAndListednessValue.put(WONDER_DRUG_CORE.getValue(), SELECT_AN_OPTION.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_INVESTIGATIVE.getValue(), SELECT_AN_OPTION.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_MARKETED.getValue(), SELECT_AN_OPTION.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_FRANCE.getValue(), SELECT_AN_OPTION.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_CANADIAN_MONOGRAPH.getValue(), UNASSESSED.getValue());
        feverDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_SPAIN.getValue(), SELECT_AN_OPTION.getValue());


        testDatasheetAndListednessValue.put(WONDER_DRUG_CORE.getValue(), SELECT_AN_OPTION.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_INVESTIGATIVE.getValue(), SELECT_AN_OPTION.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_MARKETED.getValue(), SELECT_AN_OPTION.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_FRANCE.getValue(), SELECT_AN_OPTION.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_CANADIAN_MONOGRAPH.getValue(), UNASSESSED.getValue());
        testDatasheetAndListednessValue.put(WONDER_DRUG_LOCAL_DATASHEET_SPAIN.getValue(), SELECT_AN_OPTION.getValue());
*/
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductType(NON_COMPANY_SUSPECT)
                .setValueAndPressEnterProductNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .clickSave();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter(EventEncodingTerms.FEVER)
                .verifyEncodedSuccessfullyMessageAndClickClose()
                .clickOnSaveButton();

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.EVENT_AS_REPORTED, EventEncodingTerms.FEVER, RelatedList.EVENTS.getText());

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewEvent()
                .setEventAsReportedAndPressEnter("Test")
                .verifyEncodedFailureMessageAndClickClose()
                .clickOnSaveButton();

        UnifiedPageFactory.getCaseProcessingComponents().expandSection(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText());

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyCountForItemsForSection(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText(), 2);

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.EVENT, EventEncodingTerms.PYREXIA, RelatedList.EVENT_PRODUCT_ASSESSMENT.getText());
        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.PRODUCT_NAME, UIStrings.IVP_PRODUCT_1, RelatedList.EVENT_PRODUCT_ASSESSMENT.getText());

        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.EVENT, "Test", RelatedList.EVENT_PRODUCT_ASSESSMENT.getText());
        UnifiedPageFactory.getCaseProcessingComponents()
                .verifyGridText(UIStrings.PRODUCT_NAME, UIStrings.IVP_PRODUCT_1, RelatedList.EVENT_PRODUCT_ASSESSMENT.getText());


        UnifiedPageFactory.getCaseDetailsPage().expandEventProductAssessment().clickOnEventProductAssessmentInGrid(EventEncodingTerms.PYREXIA);

        /*

        Use below query to know auto population of Listedness value

        select id,IVPBASE__Calculated_Datasheet__c,tolabel(IVPBASE__Listedness_v1__c),IVPBASE__Calculated_Listedness__c,
        IVPBASE__Datasheet__c,IVPBASE__Datasheet__r.IVPBASE__Autolistedness_Option__c,IVPBASE__Drug_Reaction__r.IVPBASE__Reaction__r.IVPBASE__Meddra_Ref_Id__c,
        IVPBASE__Drug_Reaction__r.IVPBASE__CSR__c
        from IVPBASE__CSR_Prod_Reaction_Listedness__c
        where IVPBASE__Drug_Reaction__r.IVPBASE__CSR__r.IVPCINT__Intake__c ='a6MHs000000b5HnMAI'

         */


        UnifiedPageFactory.getEventProductAssessmentFullView()
                .verifyCausalityAssessmentSection()
                .verifyThatListednessAssessmentIsNotEmpty();

        feverDatasheetAndListednessValue.forEach((datasheet, listedness) ->
                UnifiedPageFactory.getEventProductAssessmentFullView()
                        .verifyListednessValueForDataSheet(datasheet, listedness));

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

        UnifiedPageFactory.getCaseDetailsPage().expandEventProductAssessment().clickOnEventProductAssessmentEditIcon(EventEncodingTerms.PYREXIA);

        UnifiedPageFactory.getEventProductAssessmentFullViewEdit()
                .selectListednessAssessmentListednessPicklist("Wonder Drug Local Datasheet - Canadian Monograph", UNLISTED.getValue())
                .selectListednessAssessmentJustificationPicklist("Other")
                .setjustificationText("Wonder Drug Local Datasheet - Canadian Monograph", "Testing Comments")
                .clickSave();
        UnifiedPageFactory.getEventProductAssessmentFullViewEdit().clickClose();

        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.EVENT, EventEncodingTerms.PYREXIA);

        UnifiedPageFactory.getEventProductAssessmentFullView()
                .verifyDataSheetRowValues("Wonder Drug Local Datasheet - Canadian Monograph", UNLISTED.getValue())
                .verifyDataSheetRowValues("Wonder Drug Local Datasheet - Canadian Monograph", "Other")
                .verifyDataSheetRowValues("Wonder Drug Local Datasheet - Canadian Monograph", "Testing Comments")

                .verifyModelWindowIsOpenUpOnLicenseButtonClick("Wonder Drug Local Datasheet - Canadian Monograph")
                .verifyAllListednessPicklistValue(UNLISTED.getValue())
                .verifyAllJustificationPicklistValue("Other")
                .verifyAllJustificationTextValue("Testing Comments")
                .enterJustificationTextValue("Canada", "Testing Comments Updated")
                .verifySaveAndCancelButtonsAndClick(UIStrings.SAVE)
                .verifyJustificationTextValue("Canada", "Testing Comments Updated")
                .closeLicenseModelWindow()
                .clickOnRadioButton("Test")

// 2nd scenario
                .verifyCausalityAssessmentSection()
                .verifyThatListednessAssessmentIsNotEmpty();


        testDatasheetAndListednessValue.forEach((datasheet, listedness) ->
                UnifiedPageFactory.getEventProductAssessmentFullView()
                        .verifyListednessValueForDataSheet(datasheet, listedness));

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
        UnifiedPageFactory.getCaseProcessingComponents().expandSection(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText());
        UnifiedPageFactory.getCaseProcessingComponents().clickGridEditIcon(RelatedList.EVENT_PRODUCT_ASSESSMENT.getText(), "Test");


        UnifiedPageFactory.getEventProductAssessmentFullViewEdit()
                .selectListednessAssessmentListednessPicklist("Wonder Drug Local Datasheet - Canadian Monograph", LISTED.getValue())
                .selectListednessAssessmentJustificationPicklist("Other")
                .setjustificationText("Wonder Drug Local Datasheet - Canadian Monograph", "Testing Comments")
                .clickSave();

        UnifiedPageFactory.getCaseProcessingComponents()
                .clickGridLink(UIStrings.EVENT, "Test");

        UnifiedPageFactory.getEventProductAssessmentFullView()
                .verifyDataSheetRowValues("Wonder Drug Local Datasheet - Canadian Monograph", LISTED.getValue())
                .verifyDataSheetRowValues("Wonder Drug Local Datasheet - Canadian Monograph", "Other")
                .verifyDataSheetRowValues("Wonder Drug Local Datasheet - Canadian Monograph", "Testing Comments")

                .verifyModelWindowIsOpenUpOnLicenseButtonClick("Wonder Drug Local Datasheet - Canadian Monograph")
                .verifyAllListednessPicklistValue(LISTED.getValue())
                .verifyAllJustificationPicklistValue("Other")
                .verifyAllJustificationTextValue("Testing Comments")
                .enterJustificationTextValue("Canada", "Testing Comments Updated")
                .verifySaveAndCancelButtonsAndClick(UIStrings.SAVE)
                .verifyJustificationTextValue("Canada", "Testing Comments Updated")
                .closeLicenseModelWindow()
                .clickOnRadioButton("Test");


    }
}
