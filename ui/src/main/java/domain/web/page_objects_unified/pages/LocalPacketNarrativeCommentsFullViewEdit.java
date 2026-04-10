package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.dto.LocalNarrativeAndCaseCommentsFieldsBooleanDto;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.Objects;

import static db.labels.UiSheetLabelsFromSnowflake_A_C.CASE_NARRATIVE_REPORTING_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__NA;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.CASE_NARRATIVE__NARRATIVE_AND_CASE_COMMENTS__CASE_NARRATIVE;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

public class LocalPacketNarrativeCommentsFullViewEdit implements ILocalPacketNarrativeCommentsFullViewEdit {

    private SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(parent);


    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldIsEnabled(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }

    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldIsEnabledNew(String fieldLabel, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsEnabled(fieldLabel) == shouldBeEnabled);
        Assert.assertEquals(fullViewEditComponent.checkIfFieldIsEnabledNew(fieldLabel), shouldBeEnabled, "Field state is not as expected");
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }

    @Override
    public ILocalPacketEventProdAssessmentFullViewEdit verifyIfFieldsAreEnabled(LocalNarrativeAndCaseCommentsFieldsBooleanDto fieldsDto) {

        if (Objects.nonNull(fieldsDto.getCaseNarrative())) {
            verifyIfFieldIsEnabledNew(CASE_NARRATIVE__NARRATIVE_AND_CASE_COMMENTS__CASE_NARRATIVE.getLocalizedLabel(), fieldsDto.getCaseNarrative());
        }
        if (Objects.nonNull(fieldsDto.getCaseNarrativeReportingLanguage())) {
            verifyIfFieldIsEnabledNew(CASE_NARRATIVE_REPORTING_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel(), fieldsDto.getCaseNarrativeReportingLanguage());
        }
        if (Objects.nonNull(fieldsDto.getNarrativeSupplement())) {
            verifyIfFieldIsEnabledNew(NARRATIVE_SUPPLEMENT__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel(), fieldsDto.getNarrativeSupplement());
        }
        if (Objects.nonNull(fieldsDto.getNarrativeSupplementReportingLanguage())) {
            verifyIfFieldIsEnabledNew(NARRATIVE_SUPPLEMENTREPORTING_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel(), fieldsDto.getNarrativeSupplementReportingLanguage());
        }
        if (Objects.nonNull(fieldsDto.getReporterComments())) {
            verifyIfFieldIsEnabled(REPORTER_COMMENTS__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel(), fieldsDto.getReporterComments());
        }
        if (Objects.nonNull(fieldsDto.getReporterCommentsReportingLanguage())) {
            verifyIfFieldIsEnabled(REPORTER_COMMENTS_REPORTING_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel(), fieldsDto.getReporterCommentsReportingLanguage());
        }
        if (Objects.nonNull(fieldsDto.getLocalComments())) {
            verifyIfFieldIsEnabled(LOCAL_COMMENTS__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel(), fieldsDto.getLocalComments());
        }
        return UnifiedPageFactory.getLocalPacketEventProdAssessmentFullViewEdit();
    }

    @Override
    public ILocalPacketView clickCancelButton() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getLocalPacketView();
    }

}
