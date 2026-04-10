package domain.web.page_objects_unified.overlays;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.INarrativeCaseCommentsFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.openqa.selenium.Keys;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static utils.LocalizationUtils.translate;

public class CPCaseNarrativeOverlay implements ICPCaseNarrativeOverlay {

    private SelenideElement parent = $x("//*"),caseNarrative = $x("//*[contains(@name,'"+ SystemProperties.NAMESPACE_CORE +"__Assessment__c')]"),
            caseNarrative_LocalLanguage = $x("//*[contains(@name,'"+ SystemProperties.NAMESPACE_CORE +"__Narrative__c')]"), narrativeSupplement = $x("//*[contains(@name,'"+ SystemProperties.NAMESPACE_CORE +"__Narrative_Supplement__c')]"),
            reporterComments = $x("//*[contains(@name,'"+ SystemProperties.NAMESPACE_CORE +"__Case_Assessment_Reporter_Comment__c')]"),reporterComments_Local_Language=$x("//*[contains(@name,'"+ SystemProperties.NAMESPACE_CORE +"__Reporter_Comment_Local__c')]"),
            localComments_Local_Language = $x("//*[contains(@name,'"+ SystemProperties.NAMESPACE_CORE +"__Comment__c')]");
    private final SelenideElement parentNarrativeGenerator = $x("//div[@role='dialog'][.//*[text()='" + translate(UIStrings.NARRATIVE_GENERATOR) + "']]");

    private final OverlaysComponent overlaysComponent = new OverlaysComponent(parentNarrativeGenerator);

    @Override
    public ICPCaseNarrativeOverlay caseNarrative(String value) {
        caseNarrative.should(Condition.visible, Duration.ofSeconds(10)).setValue(value).sendKeys(Keys.ARROW_DOWN);
        actions().sendKeys(Keys.ENTER).build().perform();
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }
    @Override
    public ICPCaseNarrativeOverlay caseNarrative_LocalLanguage(String value) {
        caseNarrative_LocalLanguage.should(Condition.visible,Duration.ofSeconds(10));
        executeJavaScript("arguments[0].value='"+value+"';",caseNarrative_LocalLanguage);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }
    @Override
    public ICPCaseNarrativeOverlay narrativeSupplement(String value) {
        narrativeSupplement.should(Condition.visible,Duration.ofSeconds(10));
        executeJavaScript("arguments[0].value='"+value+"';",narrativeSupplement);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }
    @Override
    public ICPCaseNarrativeOverlay reporterComments(String value) {
        reporterComments.should(Condition.visible,Duration.ofSeconds(10));
        executeJavaScript("arguments[0].value='"+value+"';",reporterComments);
    return UnifiedPageFactory.getCaseNarrativeOverlay();
    }

    @Override
    public ICPCaseNarrativeOverlay reporterComments_Local_Language(String value) {
        reporterComments_Local_Language.should(Condition.visible,Duration.ofSeconds(10));
        executeJavaScript("arguments[0].value='"+value+"';",reporterComments_Local_Language);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }

    @Override
    public ICPCaseNarrativeOverlay localComments_Local_Language(String value) {
        localComments_Local_Language.should(Condition.visible,Duration.ofSeconds(10));
        executeJavaScript("arguments[0].value='"+value+"';",localComments_Local_Language);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }
    @Override
    public ICPCaseNarrativeOverlay selectTemplates(String template) {
        overlaysComponent.setValueToSelectField(UIStrings.TEMPLATES, template);
        return UnifiedPageFactory.getCaseNarrativeOverlay();
    }

    @Override
    public INarrativeCaseCommentsFullViewEdit clickSelect() {
        overlaysComponent.clickButton(translate(UIStrings.SELECT));
        return UnifiedPageFactory.getNarrativeCaseCommentsFullViewEdit();
    }
}
