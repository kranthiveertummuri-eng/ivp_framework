package domain.web.page_objects_unified.pages;

import data.enums.ProductEncoding;
import domain.web.page_objects_unified.overlays.IStudyOverlay;

import java.util.List;

public interface IStudyFullView {
    IStudyFullView productCount();


    IStudyFullView clickOnConfirmationPopupMsg(String popUpMsg, String actionBtn);

    IStudyFullView clickOnButton(String labelName, String fieldName, String buttonName);

    IStudyFullView verifyColumnsInGrid(String labelName, List<String> list);

    IStudyFullView verifyButton(String labelName, String fieldName, String buttonName);

    IStudyOverlay clickOnEditButtonFullView();

    IStudyOverlay clickEditButtonFullView();

    IStudyFullView clickOnSaveButtonFullView();

    IStudyFullView clickGridLink(String labelName, String linkValue);

    IStudyFullView clickGridLinkIntake(String labelName, String linkValue);

    IStudyFullView clickGridLinkStudyInfoPage(String labelName, String linkValue);

    IStudyFullView clickStudyDeleteIcon(String labelName, String linkValue);

    IStudyFullView verifyDeleteConfirmationPopup();

    IStudyFullView cancelDeleteConfirmationPopup();

    IStudyFullView continueDeleteConfirmationPopup();

    IStudyFullView verifyCodedIconSuccess();

    IStudyFullView verifyCodedIconSuccessOnStudyArmInfo();

    Object clickGridEditIcon(String labelName, String linkValue);

    IStudyFullView verifyEditButtonFullViewNotPresent();

    IStudyFullView verifyProductNameChangeButtonNotPresent();

    IStudyFullView verifychangeBlindingStatusButtonNotPresent();

    IStudyFullView verifyStudyProductsGridContainsProduct(String expectedProductName);

    IStudyFullView expandGrid(String field);

    IStudyFullView verifyStudyTabName(String tabName);

    IStudyFullView expandStudyProducts();

    IStudyFullView verifyColumnValueCount(String column, int count);

    IStudyFullView verifyValuesForColumn(String column, List<String> list);

    IStudyFullView verifyDateFormatOfUnblindingDateField();

    IStudyArmFullView clickOnStudyArmInGrid(String studyArmName);

    IStudyFullView verifyStudyArmsGridValues(List<String> studyArmsValues);

    IStudyFullView verifyThatStudyProductGridContainsItem(String productName);

    IStudyFullView verifyProductGridValues(List<String> productValues);

    IStudyFullView verifyStudyProductBlindingStatus(String productName, String blindingStatus);

    IStudyFullView verifyStudyProductUnblindingUser(String productName, String blindingUser);

    IStudyFullView verifyStudyProductUnblindingDate(String productName, String unblindingDate);

    IStudyFullView verifyStudyProductEncoding(String productNameAsReported, boolean shouldBeEncoded);

    IStudyFullView verifyProductEncoding(String productNameAsReported, ProductEncoding productEncoding);
}
