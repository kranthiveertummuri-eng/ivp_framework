package domain.web.pageobjects.overlays.caseintake.recordinformation.patient;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Selenide.$x;

public class PatientMedicalHistoryFullView implements IMedicalHistoryFullView {

    private final SelenideElement closeSection = $x(".//button[@type='button' and @title =\"Close Patient's Medical History\"]");

    private final SelenideElement parent = $x("(//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')])[last()]");

    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public IMedicalHistoryFullView verifyConditionAsReported(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Condition As Reported"), value);
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IMedicalHistoryFullView verifyContinuing(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Continuing"), value);
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IMedicalHistoryFullView verifyComments(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Comments"), value.trim());
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IMedicalHistoryFullView verifyStartDate(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Start Date"), value.toUpperCase());
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public IMedicalHistoryFullView verifyEndDate(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("End Date"), value.toUpperCase());
        return CaseIntakePageFactory.getPatientMedicalHistoryFullView();
    }

    @Override
    public void closeRecordTab() {
        closeSection.shouldHave(Condition.visible).execute(JavaScriptFunction.jsClick());
    }
}
