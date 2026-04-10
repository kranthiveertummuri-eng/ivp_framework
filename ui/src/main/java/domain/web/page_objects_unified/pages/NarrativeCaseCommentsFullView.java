package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.CSRAssessmentFields;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.SeleniumUtils;
import utils.TimeUtils;

import java.util.HashSet;
import java.util.List;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class NarrativeCaseCommentsFullView implements INarrativeCaseCommentsFullView {
    private final SelenideElement parent = $x("//p[contains(@id, '__CSR_Assessment__')]");
    private final SelenideElement editButton = parent.$$("button").findBy(exactText(LocalizationUtils.translate("Edit")));
    private final GridComponent gridComponent = new GridComponent(parent);
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public INarrativeCaseCommentsFullView verifyCompanyDiagnosisText(String CDtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel(), CDtext);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyNarrativeSupplementTextEn(String NStext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.NARRATIVE_SUPPLEMENT_EN.getLabel(), NStext);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyReporterCommentsTextEn(String RCtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.REPORTER_COMMENTS_EN.getLabel(), RCtext);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyCompanyCommentsTextEn(String CCtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.COMPANY_COMMENTS_EN.getLabel(), CCtext);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyCaseNarrativeTextEn(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel(), text);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifySenderCommentsTextEn(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.SENDER_COMMENTS_EN.getLabel(), text.replaceAll(" {2}", " "));
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyAnalysisOfSimilarEventsTextEn(String ASEtext) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, CSRAssessmentFields.ANALYSIS_OF_SIMILAR_EVENTS_EN.getLabel(), ASEtext);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyNarrativeSupplementTextJa(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(CSRAssessmentFields.NARRATIVE_SUPPLEMENT_JA.getLabel()), text);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyReporterCommentsTextJa(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(CSRAssessmentFields.REPORTER_COMMENTS_JA.getLabel()), text);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyCompanyCommentsTextJa(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(CSRAssessmentFields.COMPANY_COMMENTS_JA.getLabel()), text);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyCaseNarrativeTextJa(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(CSRAssessmentFields.NARRATIVE_TEXT_JA.getLabel()), text);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifySenderCommentsTextJa(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(CSRAssessmentFields.SENDER_COMMENTS_JA.getLabel()), text.replaceAll(" {2}", " "));
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyAnalysisOfSimilarEventsTextJa(String text) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(CSRAssessmentFields.ANALYSIS_OF_SIMILAR_EVENTS_JA.getLabel()), text);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public ICompanyDiagnosisFullViewEdit clickNewCompanyDiagnosis() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.COMPANY_DIAGNOSIS.getText()));
        return UnifiedPageFactory.getCompanyDiagnosisFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyCaseNarrativeExactValue(String caseNarrative) {
        TimeUtils.tryWaitUntil(() -> caseNarrative.equals(fullViewComponent.getFieldText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(CSRAssessmentFields.NARRATIVE_TEXT_EN.getLabel()), caseNarrative);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyTranslationButtonIsVisible(boolean isOn) {
        Assert.assertEquals(fullViewComponent.isTranslationButtonOn(), isOn);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullView clickOnTranslationButton() {
        fullViewComponent.clickOnTranslationButton();
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit clickOnEditButton() {
        fullViewComponent.clickComponentEdit();
        SeleniumUtils.waitUntil(editButton, Condition.disappear);
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }

    @Override
    public INarrativeCaseCommentsFullView verifyTranslatedFields(List<String> fields) {
        List<String> multilingualFields = fullViewComponent.getMultilingualFields();
        Assert.assertTrue(new HashSet<>(multilingualFields).containsAll(fields));
        return UnifiedPageFactory.getNarrativeCaseCommentsFullView();
    }
}
