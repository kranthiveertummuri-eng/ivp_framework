package domain.web.pageobjects.overlays.caseintake.recordinformation;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Selenide.$x;
import static org.testng.Assert.assertTrue;

public class CaseStudyGroupFullView implements ICaseStudyGroupFullView {

    private final SelenideElement parent = $x("//p[contains(@id, 'CSR_Study_Arm__')]");
    private SelenideElement
            studyProtocolPhase = parent.$x(".//span[text()='Study Protocol Phase']").parent().$x(".//lightning-formatted-text"),
            startDateActual = parent.$x(".//label[text()='Start Date Actual']").parent().$x(".//lightning-formatted-text"),
            endDateActual = parent.$x(".//label[text()='End Date Actual']").parent().$x(".//lightning-formatted-text"),
            blindingStatus = parent.$x(".//span[text()='Blinding Status']").parent().$x(".//lightning-formatted-text"),
            studyArmName = parent.$x(".//span[text()='Study Arm Name']").parent().$x(".//lightning-formatted-text"),
            studyArmStage = parent.$x(".//span[text()='Study Arm Stage']").parent().$x(".//lightning-formatted-text"),
            studyArmPhase = parent.$x(".//label[text()='Study Arm Phase']").parent().$x(".//lightning-formatted-text"),
            blindingType = parent.$x(".//label[text()='Blinding Type']").parent().$x(".//lightning-formatted-text"),
            startDate = parent.$x(".//span[text()='Start Date']").parent().$x(".//lightning-formatted-text"),
            endDate = parent.$x(".//span[text()='End Date]").parent().$x(".//lightning-formatted-text"),
            active = parent.$x(".//span[text()='Active']").parent().$x(".//lightning-formatted-text"),
            coded = parent.$x(".//span[text()='Coded']").parent().$x(".//lightning-formatted-text");


    @Override
    public ICaseStudyGroupFullView verifyHierarchyFields(boolean isCoded) {
        if (isCoded) {
            assertTrue(studyArmName.getText().length() > 1, "Study Arm Name field is not populated!");
            assertTrue(studyArmStage.getText().length() > 1, "Start Arm Stage field is not populated!");
            assertTrue(studyArmPhase.getText().length() > 1, "Start Arm Phase field is not populated!");
            assertTrue(blindingType.getText().length() > 1, "Blinding Type field is not populated!");
            assertTrue(active.parent().getText().length() >= 1, "Active field is not populated!");
        } else {
            assertTrue(studyArmName.getText().length() > 1, "Study Arm Name field is not populated!");
            assertTrue(studyArmStage.getText().length() > 1, "Start Arm Stage field is not populated!");
            assertTrue(studyArmPhase.getText().length() > 1, "Start Arm Phase field is not populated!");
            assertTrue(blindingType.getText().length() > 1, "Blinding Type field is not populated!");
            assertTrue(active.parent().getText().length() > 1, "Active field is not populated!");
        }

        return CaseIntakePageFactory.getCaseStudyGroupFullView();
    }
}