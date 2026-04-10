package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.dto.LocalProductFieldsBooleanDto;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.Objects;

import static db.labels.UiSheetLabelsFromSnowflake_A_C.APPROVAL_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LocalPacketProdFullViewEdit implements ILocalPacketProdFullViewEdit {
    private SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);

    @Override
    public ILocalPacketProdFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketProdFullViewEdit();
    }

    @Override
    public ILocalPacketProdFullViewEdit verifyIfFieldIsEnabledNew(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabledNew(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketProdFullViewEdit();
    }

    @Override
    public ILocalPacketProdFullViewEdit verifyIfFieldsAreEnabled(LocalProductFieldsBooleanDto fieldsDto) {

        if (Objects.nonNull(fieldsDto.getProductName())) {
            verifyIfFieldIsEnabled(PRODUCT_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel(), fieldsDto.getProductName());
        }
        if (Objects.nonNull(fieldsDto.getApprovalName())) {
            verifyIfFieldIsEnabled(APPROVAL_NAME__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel(), fieldsDto.getApprovalName());
        }
        if (Objects.nonNull(fieldsDto.getProductIndicator())) {
            verifyIfFieldIsEnabledNew(PRODUCT_INDICATOR__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel(), fieldsDto.getProductIndicator());
        }
        if (Objects.nonNull(fieldsDto.getProductCategory())) {
            verifyIfFieldIsEnabled(PRODUCT_CATEGORY__LOCAL_PACKAGE_COUNTRY_PRODUCT_FIELDS__NA.getLocalizedLabel(), fieldsDto.getProductCategory());
        }
        return UnifiedPageFactory.getLocalPacketProdFullViewEdit();
    }

    @Override
    public ILocalPacketView clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketView();
    }

}
