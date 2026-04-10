package domain.web.pageobjects.overlays.caseintake.recordinformation.patient;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import utils.LocalizationUtils;
import org.testng.Assert;

import static com.codeborne.selenide.Selenide.$$x;

public class PatientFullView implements IPatientFullView {

    private final SelenideElement parent = $$x("//p[contains(@id, 'CSR_Patient__c')]")
            .filter(Condition.visible).get(0);
    private final String fieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-text";
    private final String numberFieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-number";



    @Override
    public IPatientFullView verifyCaseErrorDVCCount(int expectedSize) {

       ElementsCollection dvcCount = $$x("//div[contains(@class,'windowViewMode-maximized active')]//div[contains(@class,'business_warnings') or contains(@class,'business_errors')]");
        Assert.assertEquals(expectedSize,dvcCount.size());
        return CaseIntakePageFactory.getPatientFullView();
    }


    @Override
    public IPatientFullView verifyInitials(String value) {
        return verifyField(value, "Initials");
    }

    @Override
    public IPatientFullView verifyAge(int value) {
        return verifyNumberField(String.valueOf(value), "Age at Onset");
    }

    @Override
    public IPatientFullView verifyAgeUnit(String value) {
        return verifyField(value, "Age at Onset [Unit]");
    }

    @Override
    public IPatientFullView verifyWeight(double value) {
        return verifyNumberField(String.valueOf(value), LocalizationUtils.translate("Weight"));
    }

    @Override
    public IPatientFullView verifyHeight(double value) {
        return verifyNumberField(String.valueOf(value), LocalizationUtils.translate("Height"));
    }

    @Override
    public IPatientFullView verifyGender(String value) {
        return verifyField(LocalizationUtils.translate(value), LocalizationUtils.translate("Gender"));
    }

    @Override
    public IPatientFullView verifyGestationPeriod(int value) {
        return verifyNumberField(String.valueOf(value), "Gestation Period");
    }

    @Override
    public IPatientFullView verifyGestationPeriodUnit(String value) {
        return verifyField(value, "Gestation Period [Unit]");
    }

    @Override
    public IPatientFullView verifyDateOfBirth(String value) {
        return verifyField(value, LocalizationUtils.translate("Date of Birth"));
    }

    @Override
    public IPatientFullView verifyLastMenstrualPeriod(String value) {
        return verifyField(value, LocalizationUtils.translate("Last Menstrual Period"));
    }

    @Override
    public IPatientFullView verifyPatientSubjectId(String value) {
        return verifyField(value, "Patient / Subject ID");
    }

    @Override
    public IPatientFullView verifyPatientComment(String value) {
        return verifyField(value, "Comments");
    }

    private IPatientFullView verifyField(final String value, final String fieldName) {
        parent.$x(String.format(fieldFormat, fieldName)).shouldHave(Condition.text(value));
        return CaseIntakePageFactory.getPatientFullView();
    }

    private IPatientFullView verifyNumberField(final String value, final String fieldName) {
        parent.$x(String.format(numberFieldFormat, fieldName)).shouldHave(Condition.text(value));
        return CaseIntakePageFactory.getPatientFullView();
    }
}
