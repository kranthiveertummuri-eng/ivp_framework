package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.IStudyFullView;
import domain.web.page_objects_unified.pages.IStudyFullViewEdit;
import domain.web.page_objects_unified.pages.ICaseDetails;

import java.util.ArrayList;
import java.util.List;

public interface IStudyOverlay {
    ArrayList<String> getStoredValue();

    IStudyOverlay checkProductNameChangeButtonPresent();

    IStudyOverlay verifyAddButtonIsEnabled();

    IStudyOverlay selectStudyProduct(String studyProductName);

    IStudyOverlay selectStudyProducts(List<String> studyProductNames);

    IStudyOverlay removeStudyProducts(List<String> studyProductNames);

    IStudyOverlay removeStudyProduct(String studyProductName);

    IStudyOverlay verifyIfStudyProductAreInSelectedGrid(List<String> studyProducts);

    IStudyOverlay verifyIfStudyProductIsInSelectedGrid(String studyProductName);

    IStudyOverlay checkProductNameChangeButtonNotPresent();

    IStudyOverlay verifyProductFormat(String productFullName);

    IStudyOverlay storeFirstProductNameFromProductGrid();

    IStudyOverlay reloadTab();

    IStudyOverlay changeBlindingStatus(String productName, String blindingStatusToSet);

    IStudyOverlay VerifyBlindingStatusValue(String expected);

    IStudyOverlay StoreValue(String label);

    IStudyOverlay changeProductNameforUnblindFirst(String value);

    IStudyOverlay verifyradiobuttonCount(int count);

    IStudyOverlay closeOpenTabCP(String productId, int index);

    IStudyOverlay clickGridSecondTime(String labelName, String fieldName);

    IStudyOverlay verifyTitle(String title);

    IStudyOverlay closeOpenTab(String productId);

    IStudyOverlay editButton(int index);

    IStudyOverlay clickEdit();

    IStudyOverlay editGrid(String labelName, String fieldName);

    ICaseDetails clickSaveButton();

    IStudyFullView clickSaveButtonAndGetToStudyFullView();

    IStudyOverlay studyCaseEdit();

    IStudyOverlay verifyInactiveStudiesWarning();

    IStudyOverlay pressEnter();

    IStudyOverlay verifyInactiveStudiesWarningIntake();

    IStudyOverlay verifyInactiveStudiesWarningCase();


    IStudyOverlay clickInactiveStudiesToggleOn();

    IStudyOverlay clickInactiveStudiesToggleOff();

    IStudyOverlay verifyInactiveStudiesToggleOn();

    IStudyOverlay verifyInactiveStudiesToggleOff();

    IStudyOverlay inactiveStudiesExc();

    IStudyOverlay addProduct();

    IStudyOverlay addProductUntilDropDownEnable(String blindingStatus);

    IStudyOverlay addAllProduct();

    IStudyOverlay selectRunIn();

    String getProductValue();

    IStudyOverlay addGroup();

    IStudyOverlay oneStudyGroupOneProduct();

    IStudyOverlay clickSearchButton();

    IStudyOverlay deleteStudyProduct();

    IStudyOverlay verifyNoticeMessage(String message);

    IStudyOverlay selectStudyGroup(String number);

    IStudyOverlay verifyStudyPopupGridLinkOrder(List<String> list);

    IStudyOverlay enterProtocolInBrowser(String id);

    IStudyOverlay clearProtocolInBrowser();

    IStudyOverlay enterProtocolID(String id);

    IStudyOverlay clickStudyBrowser();

    IStudyOverlay selectStudyItemOne();

    IStudyOverlay selectAnyStudyItem(String itemNumber);

    IStudyOverlay clickStudyBrowserSelectionBtn();

    IStudyFullViewEdit clickSelect();

    IStudyOverlay verifyBlindingStatusValue(String value1);

    IStudyOverlay verifyBlindingStatus2Value(String value1);

    IStudyOverlay verifyColumnValuebyIndex(String column, String value1, int index);

    IStudyOverlay changeBlindingStatus(String value);

    IStudyOverlay verifyBlindingStatusDropdownItems(String value);

    IStudyOverlay verifyProductNameDropdownItems(String value);

    IStudyOverlay changeProductNameforUnblind(String value);

    IStudyOverlay changeProductNameforUnblind(String productName, String newName);

    IStudyOverlay clickStudyBrowserAddAllBtn();

    IStudyOverlay enterProtocolId(String StudyNum);

    IStudyOverlay startDateOnStudyGroupOverlay(String item);

    IStudyOverlay endDateOnStudyGroupOverlay(String value);

    IStudyOverlay verfiyStudyProductFooterContainsFrdSlash();

    IStudyOverlay selectOpenLabelStudy(String protocolID);

    IStudyOverlay verfiyprotocolIdMessageandcolor(String message);

    IStudyOverlay selectBlindedStudy(String protocolID);

    IStudyOverlay selectFirstStudyWithBlindingTypeEqualsOpenLabel();

    IStudyOverlay selectStudyByStudyArmName(String studyArmName);

    IStudyOverlay selectStudyProduct(String protocolID, String StudyArmName);

    IStudyOverlay verfiyStudyProductFooterStudyName(String studyName);

    IStudyOverlay selectStudyProtocolPhase(String protocolID, String protocolPhase);

    IStudyOverlay verifyDeleteSuccessMessage();

    IStudyOverlay verifyFieldWithLabel(String label, String value);

    IStudyOverlay verifyValueByFieldName(String label, String value);

    String getValueByFieldName(String label);

    IStudyOverlay verifyFieldLabelPresent(String label);

    IStudyOverlay verifyItemNotPresentInProductNameDropdown(String value);

    IStudyOverlay clickCloseButton();

    IStudyOverlay verifyWarningMessage();

    IStudyOverlay clickDeleteButtonByValue(String value);

    IStudyOverlay verifyValuesForColumn(String column, List<String> list);

    IStudyOverlay verifyStudyBrowserFormPresent();

    IStudyOverlay verifyStudyAutoEncodeFailureResultPopUpMessage(String message);

    IStudyOverlay setProtocolId(String protocolId);

    IStudyOverlay selectStudyProductCheckBoxByProductName(String studyProductName);
}
