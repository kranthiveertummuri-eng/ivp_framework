package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.dto.LocalEventProductAssessmentsFieldsBooleanDto;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.util.Objects;

import static db.labels.UiSheetLabelsFromSnowflake_A_C.COMPANY_CAUSALITY__EVENT_PRODUCT_ASSESSMENT__CAUSALITY_ASSESSMENT;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

public class LocalPacketEventProdAssessmentFullViewEdit implements ILocalPacketEventProdAssessmentFullViewEdit {

    private SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }
    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        SelenideElement field = parent.$x(".//*[name()='lightning-input-field' or name()='lightning-input'][.//text()='" + fieldLabel + "']//*[name()='button' or name()='input'  or name()='textarea']");
        TimeUtils.tryWaitUntil(() -> field.isEnabled() == shouldBeEnabled);
        Assert.assertEquals(field.isEnabled(), shouldBeEnabled, fieldLabel + " field state is not as expected");
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }

    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit verifyFieldsAreEnabled(LocalEventProductAssessmentsFieldsBooleanDto fieldsDto) {

        if (Objects.nonNull(fieldsDto.getEventAsReportedEventMedDraPT())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(EVENT_AS_REPORTED_EVENT_MEDDRA_PT__LOCAL_EVENTPRODUCT_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getEventAsReportedEventMedDraPT());
        }
        if (Objects.nonNull(fieldsDto.getSeriousness())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(SERIOUSNESS__LOCAL_EVENTPRODUCT_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getSeriousness());
        }
        if (Objects.nonNull(fieldsDto.getProductName())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(PRODUCT_NAME__LOCAL_EVENTPRODUCT_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getProductName());
        }
        if (Objects.nonNull(fieldsDto.getReporterCausality())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(REPORTER_CAUSALITY__EVENT_PRODUCT_ASSESSMENT__CAUSALITY_ASSESSMENT.getLocalizedLabel(), fieldsDto.getReporterCausality());
        }
        if (Objects.nonNull(fieldsDto.getCompanyCausality())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(COMPANY_CAUSALITY__EVENT_PRODUCT_ASSESSMENT__CAUSALITY_ASSESSMENT.getLocalizedLabel(), fieldsDto.getCompanyCausality());
        }
        if (Objects.nonNull(fieldsDto.getDatasheet())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(DATASHEET__LOCAL_EVENTPRODUCT_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getDatasheet());
        }
        if (Objects.nonNull(fieldsDto.getListednessAsDetermined())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(UIStrings.LISTEDNESS_AS_DETERMINED, fieldsDto.getListednessAsDetermined());
        }
        if (Objects.nonNull(fieldsDto.getListednessAssessmentJustification())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(LISTEDNESS_ASSESSMENT_JUSTIFICATION__LOCAL_EVENTPRODUCT_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getListednessAssessmentJustification());
        }
        if (Objects.nonNull(fieldsDto.getListednessAssessmentJustificationText())) {
            verifyIfLocalPacketEventProdAssessmentFullViewEditFieldIsEnabled(LISTEDNESS_ASSESSMENT_JUSTIFICATION_TEXT__LOCAL_EVENTPRODUCT_ASSESSMENTS__NA.getLocalizedLabel(), fieldsDto.getListednessAssessmentJustificationText());
        }
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }

    @Override
    public ILocalPacketView clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketView();
    }


}
