package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.SelenideElement;
import data.models.caseprocessing.LocalNarrativeAndCaseCommentsComponentModel;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.testng.Assert;
import utils.TimeUtils;

import java.util.Objects;

import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class LocalPacketNarrativeCommentsView implements ILocalPacketNarrativeCommentsView {

    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public ILocalPacketNarrativeCommentsView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

    @Override
    public ILocalPacketNarrativeCommentsView verifyCaseNarrative(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_NARRATIVE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_NARRATIVE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()), value, "Event As Reported does not match");
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

    @Override
    public ILocalPacketNarrativeCommentsView verifyCaseNarrativeReportingLanguage(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_NARRATIVE_REPORTING_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CASE_NARRATIVE_REPORTING_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()), value, "Case Narrative Language does not match");
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

    @Override
    public ILocalPacketNarrativeCommentsView verifyNarrativeSupplement(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.NARRATIVE_SUPPLEMENT__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.NARRATIVE_SUPPLEMENT__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()), value, "Narrative Supplement does not match");
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

    @Override
    public ILocalPacketNarrativeCommentsView verifyReporterComments(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.REPORTER_COMMENTS__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.REPORTER_COMMENTS__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()), value, "Reporter Comments does not match");
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

    @Override
    public ILocalPacketNarrativeCommentsView verifyReporterCommentsLanguage(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.REPORTER_COMMENTS_LOCAL_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__CASE_COMMENTS.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_M_Z.REPORTER_COMMENTS_LOCAL_LANGUAGE__NARRATIVE_AND_CASE_COMMENTS__CASE_COMMENTS.getLocalizedLabel()), value, "Reporter Comments does not match");
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

    @Override
    public ILocalPacketNarrativeCommentsView verifyLocalCommentsLanguage(String value) {
        TimeUtils.tryWaitUntil(() -> !fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.LOCAL_COMMENTS__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()).isEmpty());
        Assert.assertEquals(fullViewComponent.getFieldTextWithoutWaitingForVisibility(UiSheetLabelsFromSnowflake_D_L.LOCAL_COMMENTS__NARRATIVE_AND_CASE_COMMENTS__NA.getLocalizedLabel()), value, "Local Comments (Local Language) does not match");
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }
    @Override
    public ILocalPacketNarrativeCommentsView verifyAllFields(LocalNarrativeAndCaseCommentsComponentModel narrativeModel) {

        if(Objects.nonNull(narrativeModel.getCaseNarrative())) {
            verifyCaseNarrative(narrativeModel.getCaseNarrative());
        }
        if(Objects.nonNull(narrativeModel.getNarrativeSupplement())) {
            verifyNarrativeSupplement(narrativeModel.getNarrativeSupplement());
        }
        if(Objects.nonNull(narrativeModel.getReporterComments())) {
            verifyReporterComments(narrativeModel.getReporterComments());
        }
        return UnifiedPageFactory.getLocalPacketNarrativeCommentsView();
    }

}
