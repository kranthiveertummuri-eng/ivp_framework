package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.dto.LocalProductDeviceBooleanDto;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.util.Objects;

public class LocalPacketProdDeviceFullViewEdit implements ILocalPacketProdDeviceFullViewEdit {

    private SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public ILocalPacketProdDeviceFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()-> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketProdVDeviceFullViewEdit();
    }

    @Override
    public ILocalPacketProdDeviceFullViewEdit verifyIfFieldsAreEnabled(LocalProductDeviceBooleanDto localProductDeviceBooleanDto) {
        if (Objects.nonNull(localProductDeviceBooleanDto.getReprocessorName())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.REPROCESSOR_NAME__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getReprocessorName());
        }
        if (Objects.nonNull(localProductDeviceBooleanDto.getStreetAddress())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getStreetAddress());
        }
        if (Objects.nonNull(localProductDeviceBooleanDto.getStreetAddress2())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.STREET_ADDRESS_2__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getStreetAddress2());
        }
        if (Objects.nonNull(localProductDeviceBooleanDto.getCity())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_A_C.CITY__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getCity());
        }
        if (Objects.nonNull(localProductDeviceBooleanDto.getStateOrProvince())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.STATE_OR_PROVINCE__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getStateOrProvince());
        }
        if (Objects.nonNull(localProductDeviceBooleanDto.getFaxNumber())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.FAX_NUMBER__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getFaxNumber());
        }
        if (Objects.nonNull(localProductDeviceBooleanDto.getEmailAddress())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.EMAIL_ADDRESS__DEVICE__REPROCESSOR_INFORMATION.getLocalizedLabel(), localProductDeviceBooleanDto.getEmailAddress());
        }
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketProdVDeviceFullViewEdit();
    }
    @Override
    public ILocalPacketProdDeviceFullViewEdit clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketProdVDeviceFullViewEdit();
    }
}
