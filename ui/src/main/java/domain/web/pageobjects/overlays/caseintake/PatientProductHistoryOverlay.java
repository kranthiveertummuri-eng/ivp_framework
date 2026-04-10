package domain.web.pageobjects.overlays.caseintake;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IMedDRABrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.ProductComponentModel;
import utils.LocalizationUtils;
import utils.SeleniumUtils;

import java.time.Duration;
import java.util.Objects;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;

public class PatientProductHistoryOverlay implements IPatientProductHistoryOverlay {


    SelenideElement parent = $x("//div[contains(@class,'modal-body')]"),


            productNameAsReported = parent.$x(".//label[text()='Product Name as Reported' or text()='Product Name As Reported']").parent().$x(".//input"),
            reactionAsReported = parent.$x(".//label[text()='Reaction As Reported']").parent().$x(".//input"),
            indicationAsReported = parent.$x(".//label[text()='Indication As Reported']").parent().$x(".//input"),
            startDate = $x(".//label[text()='"+ LocalizationUtils.translate(UIStrings.START_DATE) +"']").parent().$x(".//input"),
            endDate = $x(".//label[text()='"+LocalizationUtils.translate(UIStrings.END_DATE)+"']").parent().$x(".//input"),
            saveButton = $x("//div[contains(@class,'modal-body')] //*[text()='"+LocalizationUtils.translate(UIStrings.SAVE)+"']"),
            cancelButton = parent.$$("button").find(Condition.exactText("Cancel")),
            whoDrugBrowserIcon = $x("//div[contains(@class,'modal-body')] //*[@title='WHODrug Browser']"),
            indicationMedDRABrowser = parent.$x(".//label[text() = 'Indication As Reported']//ancestor::div[contains(@class, 'MeddraLauncher')]//button[not(@aria-describedby)]"),
            reactionMedDRABrowser = parent.$x(".//label[text() = 'Reaction As Reported']//ancestor::div[contains(@class, 'MeddraLauncher')]//button[not(@aria-describedby)]");

    @Override
    public IPatientProductHistoryOverlay verifyPopupOpen() {
        waitForHTML();
        parent.shouldBe(visible);
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay save() {
        saveButton.shouldBe(enabled,Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay cancel() {
        cancelButton.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay fillProductNameAsReported(String value) {
        productNameAsReported.clear();
        productNameAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IPatientProductHistoryOverlay fillReactionAsReported(String value) {
        reactionAsReported.clear();
        reactionAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IPatientProductHistoryOverlay fillIndicationAsReported(String value) {
        indicationAsReported.clear();
        indicationAsReported.sendKeys(value);
        return this;
    }

    @Override
    public IPatientProductHistoryOverlay fillStartDate(String value) {
        startDate.clear();
        startDate.sendKeys(value);
        return this;
    }

    @Override
    public IPatientProductHistoryOverlay verifyDATEErrorMessage(String dvcMessage) {

        $x("//*[text()='"+dvcMessage+"']")
                .shouldBe(visible, Duration.ofSeconds(25))
                .scrollIntoView(SeleniumUtils.INLINE_CENTER)
                .exists();

        return this;
    }


    @Override
    public IPatientProductHistoryOverlay fillEndDate(String value) {
        endDate.clear();
        endDate.sendKeys(value);
        return this;
    }

    @Override
    public IWhoDrugBrowserOverlay openWhoDrugBrowser() {
        whoDrugBrowserIcon.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public IMedDRABrowserOverlay openMedDRABrowser(ProductComponentModel model) {
        if (Objects.nonNull(model.getReactionAsReported()))
            reactionMedDRABrowser.execute(jsClick());
        if (Objects.nonNull(model.getIndicationAsReported()))
            indicationMedDRABrowser.execute(jsClick());
        return CaseIntakePageFactory.getMedDRABrowserOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay verifyIndicationMedDRALLT(String encodedValue) {
        Selenide.sleep(1000);
        String value = parent.$x(".//label[text() = 'Indication - MedDRA LLT']/../..").getAttribute("title");
        assertEquals(value, encodedValue, "Indication - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay verifyReactionMedDRALLT(String encodedValue) {
        Selenide.sleep(1000);
        String value = parent.$x(".//label[text() = 'Reaction - MedDRA LLT']/../..").getAttribute("title");
        assertEquals(value, encodedValue, "Reaction - MedDRA LLT has wrong value!");
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }

    @Override
    public IPatientProductHistoryOverlay verifyWDBrowserCoded(boolean isCoded) {
        String expectedColor = isCoded ? "rgba(0, 153, 51, 1)" : "rgba(22, 50, 92, 1)";
        whoDrugBrowserIcon.shouldHave(cssValue("background-color", expectedColor), Duration.ofSeconds(15));
        return CaseIntakePageFactory.getPatientProductHistoryOverlay();
    }


}