package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.StringUtilInternal;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static data.SystemProperties.NAMESPACE_CORE;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class BatchInformationFullViewEdit implements IBatchInformationFullViewEdit {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    SelenideElement batchLotNumber = parent.$x(".//lightning-input[.//@name='" + NAMESPACE_CORE + "__Batch_Lot_Id__c_NF_Toggle']//preceding-sibling::div[@class='customShow']//input");
    SelenideElement batchLotNumberToggle = parent.$x(".//lightning-input[.//@name='" + NAMESPACE_CORE + "__Batch_Lot_Id__c_NF_Toggle'] //input");
    SelenideElement expDate = $x("//input[contains(@name,'__Expiry_Date__c')]");
    SelenideElement expirationDateErrorMessage = $x("//input[contains(@name,'__Expiry_Date__c')]//ancestor::div[@role='none']//div[@class='slds-form-element__help']");
    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(GlobalHeader.ACTIVE_WINDOW_PARENT);
    @Override
    public IBatchInformationFullViewEdit clickBatchInformationSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }

    @Override
    public IBatchInformationFullViewEdit enterBatchLotNumber(String lotNumber) {
        batchLotNumber.shouldBe(visible, Duration.ofSeconds(20)).setValue(lotNumber);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit selectBatchLotNumber(String lotNumber) {
        fullViewEditComponent.setValueToSelectField(UIStrings.BATCH_LOT_NUMBER, lotNumber);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }

    @Override
    public IBatchInformationFullViewEdit selectBatchLotNumberNullFlavour(String lotNumber) {
        fullViewEditComponent.setValueToSelectField(UIStrings.BATCH_LOT_NUMBER+" (NullFlavor)", lotNumber);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }

    @Override
    public IBatchInformationFullViewEdit enterExpDate(String lotNumber) {
        TimeUtils.waitABit();
        expDate.shouldBe(visible, TimeUtils.TIMEOUT_XL).setValue(StringUtilInternal.prepareStringForDateInput(lotNumber));
        TimeUtils.waitABit(TimeUtils.TIMEOUT_M);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyBatchLotNumberFieldIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.BATCH_LOT_NUMBER), "'Batch / Lot Number' field is not visible");
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyBatchLotNumberFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.BATCH_LOT_NUMBER),value);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyBatchLotNumberNullFlavorFieldIsVisible() {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel() + UIStrings.NULL_FLAVOR_PREFIX), TimeUtils.TIMEOUT_XL);
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel() + UIStrings.NULL_FLAVOR_PREFIX), "'Batch / Lot Number (Null Flavor)' field is not visible");
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyExpirationDateFieldIsVisible() {
        Assert.assertTrue(fullViewEditComponent.checkIfFieldIsVisible(UIStrings.EXPIRATION_DATE), "'Expiration Date' field is not visible");
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyExpirationDateFieldMaxLength(String value) {
        Assert.assertEquals(fullViewEditComponent.getFieldTextMaxLength(UIStrings.EXPIRATION_DATE), value);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyExpDateErrorMessage(String expectedErrorMessage) {
        TimeUtils.tryWaitUntil(() -> expirationDateErrorMessage.isDisplayed(), TimeUtils.TIMEOUT_XL);
        Assert.assertEquals(expirationDateErrorMessage.getText(), expectedErrorMessage);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit clickToggleButton() {
        fullViewEditComponent.turnNFToggleOn(UIStrings.BATCH_LOT_NUMBER);
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
    @Override
    public IBatchInformationFullViewEdit verifyBatchLotNumberToolTipValue(String expValue) {
        Assert.assertEquals(fullViewEditComponent.getToolTipTextMessage(UIStrings.BATCH_LOT_NUMBER),
                expValue,
                "ToolTip text message for 'Batch / Lot Number' is incorrect");
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }
}
