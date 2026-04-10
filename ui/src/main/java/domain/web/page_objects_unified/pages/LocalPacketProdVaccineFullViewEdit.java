package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.dto.LocalProductVaccineBooleanDto;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.util.Objects;

public class LocalPacketProdVaccineFullViewEdit implements ILocalPacketProdVaccineFullViewEdit {

    private SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public ILocalPacketProdVaccineFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()-> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketProdVaccineFullViewEdit();
    }

    @Override
    public ILocalPacketProdVaccineFullViewEdit verifyIfFieldsAreEnabled(LocalProductVaccineBooleanDto localProductVaccineBooleanDto) {
        if (Objects.nonNull(localProductVaccineBooleanDto.getVaccineAdminsteredBy())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.VACCINE_ADMINSTERED_BY__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), localProductVaccineBooleanDto.getVaccineAdminsteredBy());
        }
        if (Objects.nonNull(localProductVaccineBooleanDto.getTitle())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.TITLE__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), localProductVaccineBooleanDto.getTitle());
        }
        if (Objects.nonNull(localProductVaccineBooleanDto.getFirstName())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), localProductVaccineBooleanDto.getFirstName());
        }
        if (Objects.nonNull(localProductVaccineBooleanDto.getMiddleName())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), localProductVaccineBooleanDto.getMiddleName());
        }
        if (Objects.nonNull(localProductVaccineBooleanDto.getLastName())) {
            verifyIfFieldIsEnabled(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel(), localProductVaccineBooleanDto.getLastName());
        }
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketProdVaccineFullViewEdit();
    }
    @Override
    public ILocalPacketProdVaccineFullViewEdit clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketProdVaccineFullViewEdit();
    }
}
