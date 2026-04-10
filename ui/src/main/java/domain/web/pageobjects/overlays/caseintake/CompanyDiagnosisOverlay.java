package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import static com.codeborne.selenide.Condition.ownText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class CompanyDiagnosisOverlay implements ICompanyDiagnosisOverlay {

    SelenideElement parent = $$x(".//h2").find(ownText("Company Diagnosis")).closest(".slds-modal__container"),
            companyDiagnosisFld = parent.$x(".//label[text()='Company Diagnosis']").parent().$x(".//input"),
            saveButton = parent.$$("button").find(Condition.exactText("Save")),
            companyDiagnosisMedDRABrowser = parent.$x(".//label[text() = 'Company Diagnosis']//ancestor::div[contains(@class, 'MeddraLauncher')]//button[@title='MedDRA Launcher']");

    @Override
    public ICompanyDiagnosisOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getCompanyDiagnosisOverlay();
    }

    @Override
    public ICompanyDiagnosisOverlay save() {
        saveButton.execute(jsClick());
        waitForHTML();
        return this;
    }

    @Override
    public ICompanyDiagnosisOverlay fillCompanyDiagnosisFld(String value) {
        companyDiagnosisFld.clear();
        companyDiagnosisFld.sendKeys(value);
        return this;
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser() {
        companyDiagnosisMedDRABrowser.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public ICompanyDiagnosisOverlay verifyCompanyDiagnosisMedDRALLT(String encodedValue) {
        Selenide.sleep(1000);
        String value = parent.$x(".//label[text() = 'Company Diagnosis - MedDRA LLT']/..").getAttribute("title");
        assertEquals(value, encodedValue, "Company Diagnosis - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getCompanyDiagnosisOverlay();
    }
}