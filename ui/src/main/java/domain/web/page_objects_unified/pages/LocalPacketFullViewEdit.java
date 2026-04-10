package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.dto.LocalPackageFieldsBooleanDto;
import data.sobjectfields.CaseLocalFields;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.util.Objects;

import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

public class LocalPacketFullViewEdit implements ILocalPacketFullViewEdit {

    private SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);



    @Override
    public ILocalPacketFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()-> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketFullViewEdit();
    }
    @Override
    public ILocalPacketFullViewEdit verifyFieldsAreEnabled(LocalPackageFieldsBooleanDto fieldsDto) {

        if(Objects.nonNull(fieldsDto.getCsrLocalID())) {
            verifyIfFieldIsEnabled(CaseLocalFields.CSR_LOCAL_ID.getLabel(), fieldsDto.getCsrLocalID());
        }
        if(Objects.nonNull(fieldsDto.getCountry())) {
            verifyIfFieldIsEnabled(CaseLocalFields.COUNTRY_OF_INCIDENCE.getLabel(), fieldsDto.getCountry());
        }
        if(Objects.nonNull(fieldsDto.getLocalLanguageForReporting())) {
            verifyIfFieldIsEnabled(CaseLocalFields.LOCAL_LANGUAGE_FOR_REPORTING.getLabel(), fieldsDto.getLocalLanguageForReporting());
        }
        if(Objects.nonNull(fieldsDto.getCaseVersion())) {
            verifyIfFieldIsEnabled(CaseLocalFields.CASE_VERSION.getLabel(), fieldsDto.getCaseVersion());
        }
        if(Objects.nonNull(fieldsDto.getManufacturerReceiptDate())) {
            verifyIfFieldIsEnabled(CaseLocalFields.MANUFACTURER_RECEIPT_DATE.getLabel(), fieldsDto.getManufacturerReceiptDate());
        }
        if(Objects.nonNull(fieldsDto.getPrimaryReporterCountry())) {
            verifyIfFieldIsEnabled(CaseLocalFields.PRIMARY_REPORTER_COUNTRY.getLabel(), fieldsDto.getPrimaryReporterCountry());
        }
        if(Objects.nonNull(fieldsDto.getCountry())) {
            verifyIfFieldIsEnabled(CaseLocalFields.COUNTRY_OF_INCIDENCE.getLabel(), fieldsDto.getCountry());
        }
        if(Objects.nonNull(fieldsDto.getCaseSerious())) {
            verifyIfFieldIsEnabled(CaseLocalFields.CASE_SERIOUS.getLabel(), fieldsDto.getCaseSerious());
        }
        if(Objects.nonNull(fieldsDto.getCaseCausality())) {
            verifyIfFieldIsEnabled(CaseLocalFields.CASE_CAUSALITY.getLabel(), fieldsDto.getCaseCausality());
        }
        if(Objects.nonNull(fieldsDto.getCaseListedness())) {
            verifyIfFieldIsEnabled(CaseLocalFields.CASE_LISTEDNESS.getLabel(), fieldsDto.getCaseListedness());
        }
        if(Objects.nonNull(fieldsDto.getMedicallyConfirmed())) {
            verifyIfFieldIsEnabled(CaseLocalFields.MEDICALLY_CONFIRMED.getLabel(), fieldsDto.getMedicallyConfirmed());
        }

        if(Objects.nonNull(fieldsDto.getNicotineUse())) {
            verifyIfFieldIsEnabled(NICOTINE_USE__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getNicotineUse());
        }
        if(Objects.nonNull(fieldsDto.getAllergicHistory())) {
            verifyIfFieldIsEnabled(UIStrings.ALLERGIC_HISTORY, fieldsDto.getAllergicHistory());
        }
        if(Objects.nonNull(fieldsDto.getAlcoholAbuse())) {
            verifyIfFieldIsEnabled(UIStrings.ALCOHOL_ABUSE, fieldsDto.getAlcoholAbuse());
        }
        if(Objects.nonNull(fieldsDto.getDrugAbuse())) {
            verifyIfFieldIsEnabled(DRUG_ABUSE__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getDrugAbuse());
        }
        if(Objects.nonNull(fieldsDto.getPacemakerUser())) {
            verifyIfFieldIsEnabled(PACEMAKER_USER__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getPacemakerUser());
        }
        if(Objects.nonNull(fieldsDto.getImmunodeficiency())) {
            verifyIfFieldIsEnabled(IMMUNODEFICIENCY__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getImmunodeficiency());
        }
        if(Objects.nonNull(fieldsDto.getContraceptiveUser())) {
            verifyIfFieldIsEnabled(UIStrings.CONTRACEPTIVE_USER, fieldsDto.getContraceptiveUser());
        }
        if(Objects.nonNull(fieldsDto.getRadiotherapy())) {
            verifyIfFieldIsEnabled(RADIOTHERAPY__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getRadiotherapy());
        }
        if(Objects.nonNull(fieldsDto.getSpecialDiet())) {
            verifyIfFieldIsEnabled(SPECIAL_DIET__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getSpecialDiet());
        }
        if(Objects.nonNull(fieldsDto.getImplantUser())) {
            verifyIfFieldIsEnabled(IMPLANT_USER__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getImplantUser());
        }
        if(Objects.nonNull(fieldsDto.getMetabolicDisease())) {
            verifyIfFieldIsEnabled(METABOLIC_DISEASE__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getMetabolicDisease());
        }
        if(Objects.nonNull(fieldsDto.getOtherFreeText())) {
            verifyIfFieldIsEnabled(OTHER_FREE_TEXT__PATIENT_DETAILS__MEDICAL_STATUS.getLocalizedLabel(), fieldsDto.getOtherFreeText());
        }
        return UnifiedPageFactory.getLocalPacketFullViewEdit();
    }
    @Override
    public ILocalPacketView clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketView();
    }

}
