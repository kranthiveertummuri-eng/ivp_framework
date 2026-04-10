package domain.web.pageobjects.overlays.caseprocessing;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.LocalImputabilityAssessmentFieldsBooleanDto;
import data.models.caseprocessing.LocalImputabilityAssessmentComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.page_objects_unified.pages.*;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.Objects;

import static com.codeborne.selenide.Selenide.$x;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.*;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class ImputabilityAssessmentOverlay implements IImputabilityAssessmentOverlay {

    SelenideElement modalParent = $x(".//div[@class='modal-container slds-modal__container']//p[contains(@id, 'CSR_Prod_Reaction_Local_Imputability')]");

    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(modalParent);
    @Override
    public IImputabilityAssessmentOverlay AddAllMandatoryFields(LocalImputabilityAssessmentComponentModel imputabilityModel){
        if (Objects.nonNull(imputabilityModel.getEvent()))
            setEvent(imputabilityModel.getEvent());

        if (Objects.nonNull(imputabilityModel.getProduct()))
            setProduct(imputabilityModel.getProduct());

        if (Objects.nonNull(imputabilityModel.getChronology()))
            setChronology(imputabilityModel.getChronology());

        if (Objects.nonNull(imputabilityModel.getSemiology()))
            setSemiology(imputabilityModel.getSemiology());

        if (Objects.nonNull(imputabilityModel.getBibliography_Extrinsic_Accountability()))
            setBibliography_Extrinsic_Accountability(imputabilityModel.getBibliography_Extrinsic_Accountability());

        if (Objects.nonNull(imputabilityModel.getImputabilityScore()))
            setImputabilityScore(imputabilityModel.getImputabilityScore());

        TimeUtils.waitABit();
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay setEvent(String value) {
        fullViewEditComponent.fillAndSelectInputFieldWithSearchItemNew(
                UiSheetLabelsFromSnowflake_D_L.EVENT__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), value);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay setProduct(String value) {
        fullViewEditComponent.fillAndSelectInputFieldWithSearchItemNew(
                UIStrings.PRODUCT, value);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay setChronology(String value) {
        fullViewEditComponent.setValueToComboBoxField(
                CHRONOLOGY__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), value);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay setSemiology(String value) {
        fullViewEditComponent.setValueToComboBoxField(
                UiSheetLabelsFromSnowflake_M_Z.SEMIOLOGY__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), value);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay setBibliography_Extrinsic_Accountability(String value) {
        fullViewEditComponent.setValueToComboBoxFieldNew(
                BIBLIOGRAPHY__EXTRINSIC_ACCOUNTABILITY__IMPUTABILITY_ASSESSMENTS__NA
                        .getLocalizedLabel(), value);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay setImputabilityScore(String value) {
        fullViewEditComponent.setValueToComboBoxFieldNew(
                UiSheetLabelsFromSnowflake_D_L.IMPUTABILITY_SCORE__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), value);
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public ILocalPacketView clickSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getLocalPacketView();
    }

    @Override
    public IImputabilityAssessmentOverlay verifyIfFieldsAreEnabled(LocalImputabilityAssessmentFieldsBooleanDto fieldsDto) {

        if (Objects.nonNull(fieldsDto.getEvent())) {
            verifyIfFieldIsEnabled(EVENT__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getEvent());
        }
        if (Objects.nonNull(fieldsDto.getProduct())) {
            verifyIfFieldIsEnabled(UIStrings.PRODUCT , fieldsDto.getProduct());
        }
        if (Objects.nonNull(fieldsDto.getChronology())) {
            verifyIfFieldIsEnabled(CHRONOLOGY__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getChronology());
        }
        if (Objects.nonNull(fieldsDto.getSemiology())) {
            verifyIfFieldIsEnabled(SEMIOLOGY__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getSemiology());
        }
        if (Objects.nonNull(fieldsDto.getBibliography_Extrinsic_Accountability())) {
            verifyIfFieldIsEnabled(BIBLIOGRAPHY__EXTRINSIC_ACCOUNTABILITY__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getBibliography_Extrinsic_Accountability());
        }
        if (Objects.nonNull(fieldsDto.getAlgorithmic_Assessment())) {
            verifyIfFieldIsEnabled(ALGORITHMIC_ASSESSMENT__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getAlgorithmic_Assessment());
        }
        if (Objects.nonNull(fieldsDto.getImputabilityScore())) {
            verifyIfFieldIsEnabled(IMPUTABILITY_SCORE__IMPUTABILITY_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getImputabilityScore());
        }
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public IImputabilityAssessmentOverlay verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabledNew(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabledNew(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getImputabilityAssessmentOverlay();
    }

    @Override
    public ILocalPacketView clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketView();
    }
}
