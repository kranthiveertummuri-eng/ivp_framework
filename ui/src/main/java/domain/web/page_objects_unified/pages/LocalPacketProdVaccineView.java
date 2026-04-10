package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.models.caseprocessing.LocalProductVaccineModel;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;

import java.util.Map;
import java.util.Objects;

public class LocalPacketProdVaccineView implements ILocalPacketProdVaccineView {

    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public ILocalPacketProdVaccineView verifyIfFieldsArePresent(Map<String, Boolean> fieldsShouldBePresent) {

        for (String fieldLabel: fieldsShouldBePresent.keySet()) {
            Assert.assertEquals(fullViewComponent.checkIfFieldExists(fieldLabel), fieldsShouldBePresent.get(fieldLabel), fieldLabel + " field state does not match expected");
        }
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }
    @Override
    public ILocalPacketProdVaccineView verifyVaccineAdministerBy(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.VACCINE_ADMINSTERED_BY__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel()), expectedValue, "Vaccine Administered By field value does not match expected");
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }

    @Override
    public ILocalPacketProdVaccineView verifyTitle(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.TITLE__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel()), expectedValue, "Title field value does not match expected");
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }

    @Override
    public ILocalPacketProdVaccineView verifyFirstName(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.FIRST_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel()), expectedValue, "First Name field value does not match expected");
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }

    @Override
    public ILocalPacketProdVaccineView verifyMiddleName(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MIDDLE_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel()), expectedValue, "Middle Name field value does not match expected");
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }

    @Override
    public ILocalPacketProdVaccineView verifyLastName(String expectedValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.LAST_NAME__VACCINE__VACCINATION_ADMINISTRATION.getLocalizedLabel()), expectedValue, "Last Name field value does not match expected");
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }

    @Override
    public ILocalPacketProdVaccineView verifyAllFields(LocalProductVaccineModel vaccineModel) {
        if (Objects.nonNull(vaccineModel.getVaccineAdminsteredBy())) {
            verifyVaccineAdministerBy(vaccineModel.getVaccineAdminsteredBy());
        }
        if (Objects.nonNull(vaccineModel.getTitle())) {
            verifyTitle(vaccineModel.getTitle());
        }
        if (Objects.nonNull(vaccineModel.getFirstName())) {
            verifyFirstName(vaccineModel.getFirstName());
        }
        if (Objects.nonNull(vaccineModel.getMiddleName())) {
            verifyMiddleName(vaccineModel.getMiddleName());
        }
        if (Objects.nonNull(vaccineModel.getLastName())) {
            verifyLastName(vaccineModel.getLastName());
        }
        return UnifiedPageFactory.getLocalPacketProdVaccineView();
    }



}
