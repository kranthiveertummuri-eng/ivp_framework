package domain.web.pageobjects.overlays.caseintake.recordinformation;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class CaseStudyFullView implements ICaseStudyFullView {

    private final SelenideElement parent = $x("//p[contains(@id, 'CSR_Study__c')]");
    private SelenideElement
            protocolId = parent.$x(".//span[text()='"+ LocalizationUtils.translate("Protocol ID") +"']").parent().$x(".//lightning-formatted-text"),
            studyType = parent.$x(".//label[text()='"+LocalizationUtils.translate("Study Type")+"']").parent().$x(".//lightning-formatted-text"),
            studyDescription = parent.$x(".//span[text()='"+LocalizationUtils.translate("Study Description")+"']").parent().$x(".//lightning-formatted-text"),
            projectId = parent.$x(".//span[text()='"+LocalizationUtils.translate("Project ID")+"']").parent().$x(".//lightning-formatted-text"),
            studyPhase = parent.$x(".//label[text()='"+LocalizationUtils.translate("Study Phase")+"']").parent().$x(".//lightning-formatted-text"),
            studyTitle = parent.$x(".//span[text()='"+LocalizationUtils.translate("Study Title")+"']").parent().$x(".//lightning-formatted-text");


    @Override
    public ICaseStudyFullView verifyHierarchyFields(boolean isCoded) {
        if (isCoded) {
            assertTrue(protocolId.getText().length() > 1, "Protocol ID field is not populated!");
            assertTrue(studyType.getText().length() > 1, "Study Type field is not populated!");
            assertTrue(studyDescription.getText().length() > 1, "Study Description field is not populated!");
            assertTrue(projectId.getText().length() > 1, "Project Id field is not populated!");
            assertTrue(studyPhase.getText().length() > 1, "Study Phase field is not populated!");
            assertTrue(studyTitle.getText().length() > 1, "Study Title field is not populated!");
        } else {
            assertFalse(protocolId.getText().length() > 1, "Protocol ID field is not populated!");
            assertFalse(studyType.getText().length() > 1, "Study Type field is not populated!");
            assertFalse(studyDescription.getText().length() > 1, "Study Description field is not populated!");
            assertFalse(projectId.getText().length() > 1, "Project Id field is not populated!");
            assertFalse(studyPhase.getText().length() > 1, "Study Phase field is not populated!");
            assertFalse(studyTitle.getText().length() > 1, "Study Title field is not populated!");
        }
        return CaseIntakePageFactory.getCaseStudyFullView();
    }

    @Override
    public ICaseStudyFullView verifyProtocolId(String value) {
        protocolId.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getCaseStudyFullView();
    }

    @Override
    public ICaseStudyFullView verifyStudyType(String value) {
        studyType.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getCaseStudyFullView();
    }

    @Override
    public ICaseStudyFullView verifyStudyDescription(String value) {
        studyDescription.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(value(value));
        return CaseIntakePageFactory.getCaseStudyFullView();
    }
}
