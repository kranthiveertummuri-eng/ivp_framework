package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.CSRVersionFields;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.actions;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;

public class InitialFollowUpFullViewEdit implements IInitialFollowUpFullViewEdit {
    private final SelenideElement pageParentElement = ACTIVE_WINDOW_PARENT;
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(pageParentElement);

    @Override
    public IInitialFollowUpFullViewEdit verifyLRD(String expectedLRD) {
        TimeUtils.tryWaitUntil(() -> expectedLRD.equals(fullViewEditComponent.getFieldTextByPartialFieldName(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldTextByPartialFieldName(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel()), expectedLRD);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit verifyMRD(String expectedMRD) {
        TimeUtils.tryWaitUntil(() -> expectedMRD.equals(fullViewEditComponent.getFieldTextByPartialFieldName(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldTextByPartialFieldName(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel()), expectedMRD);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit verifyCRD(String expectedCRD) {
        TimeUtils.tryWaitUntil(() -> expectedCRD.equals(fullViewEditComponent.getFieldTextByPartialFieldName(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldTextByPartialFieldName(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel()), expectedCRD);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit setLRD(String lrdToSet) {
        fullViewEditComponent.setValueToInputByPartialFieldName(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), lrdToSet);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit setMRD(String mrdToSet) {
        fullViewEditComponent.setValueToInputField(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel(), mrdToSet);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }
    @Override
    public IInitialFollowUpFullViewEdit verifyInitialPartnerReceiptDate(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit verifyLatestPartnerReceiptDate(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit selectVersionTypePickList(String value) {
        getLightingCombobox(ACTIVE_WINDOW_PARENT, UIStrings.VERSION_TYPE, this).selectItem(value);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit verifyAmendmentPickListValues(List<String> expected) {

       List<String> actual = fullViewEditComponent.getPickListValues(UIStrings.AMENDMENT_REASON)
               .stream().collect(Collectors.toList());
       Assert.assertEquals(expected,actual);

        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }
  @Override
    public IInitialFollowUpFullViewEdit setInitialPartnerReceiptDate(String value) {
      fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_D_L.INITIAL_PARTNER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel(), value);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit setLatestPartnerReceiptDate(String value) {
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_D_L.LATEST_PARTNER_RECEIPT_DATE__CASE_OVERVIEW__INITIAL_FOLLOW_UP.getLocalizedLabel(), value);
        actions().sendKeys(Keys.TAB).perform();
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit setCRD(String crdToSet) {
        fullViewEditComponent.setValueToInputByPartialFieldName(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel(), crdToSet);
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public IInitialFollowUpFullViewEdit clickOnSaveButtonToVerifyDVC() {
        fullViewEditComponent.clickOnSaveButtonToVerifyDVC();
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }


    @Override
    public IInitialFollowUpFullViewEdit verifyFutureDateFieldErrorMessage(String field, String errorMessage) {
        Assert.assertEquals(fullViewEditComponent.getFieldWarningMessage(field), LocalizationUtils.translate(errorMessage));
        return UnifiedPageFactory.getInitialFollowUpFullViewEdit();
    }

    @Override
    public void clickCancel() {
        fullViewEditComponent.clickOnCancelButton();
    }

    @Override
    public void clickSave() {
        fullViewEditComponent.clickOnSaveButton();
    }

}
