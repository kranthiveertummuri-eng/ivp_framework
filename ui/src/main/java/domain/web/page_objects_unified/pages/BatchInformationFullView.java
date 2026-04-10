package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.TimeUtils.waitABit;

public class BatchInformationFullView implements IBatchInformationFullView {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    private final String getFieldText(String label) {
        return parent.$x(".//div[contains(@class, 'customShow')][.//*='" + label + "']/lightning-formatted-text").shouldBe(Condition.visible, TimeUtils.TIMEOUT_XL).getText();
    }
    private final FullViewComponent fullViewComponent = new FullViewComponent(GlobalHeader.ACTIVE_WINDOW_PARENT);


    @Override
    public IBatchInformationFullViewEdit clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getBatchInformationFullViewEditPage();
    }

    @Override
    public IBatchInformationFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getBatchInformationFullViewPage();
    }

    @Override
    public IBatchInformationFullView verifyBatchLotNumber(String lotNumber) {
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel()), lotNumber, "Batch Lot Number does not match");
        return UnifiedPageFactory.getBatchInformationFullViewPage();
    }
    @Override
    public IBatchInformationFullView verifyBatchLotNumberNullFlavor(String lotNumber) {
        TimeUtils.tryWaitUntil(() -> lotNumber.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel() + UIStrings.NULL_FLAVOR_PREFIX)));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.BATCH_LOT_NUMBER__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel() + UIStrings.NULL_FLAVOR_PREFIX), lotNumber);
        return UnifiedPageFactory.getBatchInformationFullViewPage();
    }
    @Override
    public IBatchInformationFullView verifyExpirationDate(String expDate) {
        for (int i = 0; i < 5; i++) {
            TimeUtils.tryWaitUntil(() -> getFieldText(UiSheetLabelsFromSnowflake_D_L.EXPIRATION_DATE__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel()).equals(expDate));
            if (getFieldText(UiSheetLabelsFromSnowflake_D_L.EXPIRATION_DATE__DRUG_VACCINE_COSMETIC__BATCH_INFORMATION.getLocalizedLabel()).equals(expDate)) {
                break;
            }
            Selenide.refresh();
        }
        Assert.assertEquals(getFieldText(UIStrings.EXPIRATION_DATE), expDate, "Expiration date does not match");
        return UnifiedPageFactory.getBatchInformationFullViewPage();
    }

    @Override
    public IBatchInformationFullView verifyBatchLotNumberToolTipValue(String expValue) {
        JavaScriptFunction.waitForHTML(); waitABit();
        Assert.assertEquals(fullViewComponent.getToolTipTextMessage(UIStrings.BATCH_LOT_NUMBER),
                expValue,
                "ToolTip text message for 'Batch / Lot Number' is incorrect");
        return UnifiedPageFactory.getBatchInformationFullViewPage();
    }

}