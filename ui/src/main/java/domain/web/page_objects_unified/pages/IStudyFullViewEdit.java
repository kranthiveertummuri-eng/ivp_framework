package domain.web.page_objects_unified.pages;

import domain.web.page_objects_unified.overlays.IStudyOverlay;

import java.util.List;

public interface IStudyFullViewEdit {

    IStudyFullViewEdit clickOnEditButtonFullView();

    ICaseDetails clickSave();

    IStudyFullView verifyGridText(String labelName, String linkValue);

    IStudyFullViewEdit verifyFieldValue(String labelName, String value);

    IStudyFullViewEdit fillProtocolID(String protocolID);

    IStudyFullViewEdit fillProtocolIDAndPressEnter(String protocolID);

    IStudyOverlay clickStudyBrowser();

    IStudyOverlay pressEnter();

    IStudyFullViewEdit pressEnterButton();

    IStudyFullViewEdit verifyNewStudyFormPresent();

    IStudyFullViewEdit verifyStudyAutoEncodeFailureResultPopUpMessage(String warningMessage);

    IStudyFullViewEdit verifyOrderOfComponentsInStudyArmGrid();

    IStudyFullViewEdit verifyStudyArmGridValues(String studyArmName, String studyArmPhase, String studyArmStage,
                                                String blindingType, String active);

    IStudyFullViewEdit verifyStudyArmDropDownTitle(String title);

    IStudyFullViewEdit addProduct();

    IStudyFullViewEdit verifyOptionsInStudyArmDropDown(List<String> listOfExpectedStudyArms);

    IStudyFullViewEdit verifyStudyArmDropDownContainsItem(String studyArmName);

    IStudyFullViewEdit verifyProductsDropDownContainsItem(String productName);

    IStudyFullViewEdit verifyProductsInProductSectionDropDown(List<String> productsList);

    IStudyFullViewEdit verifyStudyArmGridSize(int expectedCountOfRecord);

    IStudyFullViewEdit verifyStudyArmsGridContainsItem(String studyArmName);

    IStudyFullViewEdit verifyProductsGridContainsItem(String productName);

    IStudyFullViewEdit pressAddButtonForStudyArm();

    IStudyFullViewEdit pressAddButtonForStudyProduct();

    IStudyFullViewEdit selectStudyArmFromDropDownAndAddIt(String studyArmName);

    IStudyFullViewEdit selectProductFromDropDownAndAddIt(String productName);

    IStudyFullViewEdit deleteRecordFromGridByFirstColumnValue(String firstColumnValue);

    IStudyFullViewEdit verifyTrashIconIsDisabledForRecordByFirstColumnValue(String firstColumnValue);

    IStudyFullViewEdit selectStudyArmCheckBoxByStudyArmName(String studyArmName);

    IStudyFullViewEdit verifyThatNotificationNumberFieldIsPresent();

    IStudyFullViewEdit verifyNotificationNumber(String notificationNumber);

    IStudyFullViewEdit verifyThatTargetDiseaseFieldIsPresent();

    IStudyFullViewEdit verifyTargetDisease(String targetDisease);

    IStudyFullViewEdit verifyThatDevelopmentPhaseFieldIsPresent();

    IStudyFullViewEdit verifyDevelopmentPhase(String developmentPhase);

    IStudyFullViewEdit verifyThatAreSubjectsGivenInvestigationalDrugFieldIsPresent();

    IStudyFullViewEdit verifyAreSubjectsGivenInvestigationalDrug(String areSubjectsGivenInvestigationalDrug);
}
