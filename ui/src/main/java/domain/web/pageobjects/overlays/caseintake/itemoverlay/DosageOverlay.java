package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.ILightningInput;
import domain.web.pageobjects.components.caseintake.LightningInput;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.enums.caseintake.Button.CANCEL;
import static utils.JavaScriptFunction.*;

public class DosageOverlay implements IDosageOverlay{

    private final SelenideElement parent = $$("h1").find(text("Dosage Information")).closest(".modal-container");
    private final SelenideElement dosageInformationparent = $x("//div[@class='oneWorkspace active hasFixedFooter hasActiveSubtab navexWorkspace']");
    private final SelenideElement startDateField = parent.$$("label").findBy(text("Start Date")).parent().$x(".//input");
    private final SelenideElement endDateField = parent.$$("label").findBy(text("End Date")).parent().$x(".//input");
    private final SelenideElement dosageTextField = parent.$$("label").findBy(text("Dosage")).parent().$x(".//textarea");
    private final SelenideElement doseField = parent.$$("label").findBy(text("Dose")).parent().$x(".//input");
    private final SelenideElement routeOfAdministrationField = parent.$$("label").findBy(text("Route of Administration")).parent().$x(".//input");
    private final SelenideElement saveButton = parent.$$("button").find(exactText("Save"));
    private final SelenideElement cancelButton = parent.$$("button").find(exactText(CANCEL.getName()));
    private final SelenideElement closeDosageInformation =dosageInformationparent.$x(".//div[@class='wsTabset oneConsoleTabset navexConsoleTabset']//li[4]//span[contains(text(),'Close ')]");
    private final SelenideElement dosage = dosageInformationparent.$x(".//lightning-output-field/span[text()='Dosage']").parent().$x(".//lightning-formatted-text");
    private final SelenideElement routeOfAdministration = dosageInformationparent.$x(".//div/label[text()='Route of Administration']").parent().$x(".//lightning-formatted-text");
    private final SelenideElement parentROA = dosageInformationparent.$x(".//div/label[text()='Parent Route of Administration']").parent().$x(".//lightning-formatted-text");

    private ILightningInput getLightningInput(SelenideElement parent, String label){
        return new LightningInput(parent, label);
    }

    @Override
    public IDosageOverlay addStartDate(LocalDate startDate) {
        String[] startDateArr = startDate.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy")).split("-");
        startDateField.sendKeys(startDateArr[0]);
        Selenide.sleep(3000);
        startDateField.sendKeys(startDateArr[1]);
        Selenide.sleep(3000);
        startDateField.sendKeys(startDateArr[2]);
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay addEndDate(LocalDate endDate) {
        String[] endDateArr = endDate.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy")).split("-");
        endDateField.sendKeys(endDateArr[0]);
        Selenide.sleep(3000);
        endDateField.sendKeys(endDateArr[1]);
        Selenide.sleep(3000);
        endDateField.sendKeys(endDateArr[2]);
        Selenide.sleep(3000);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay addDosageText(String dosageText) {
        dosageTextField.sendKeys(dosageText);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay addDose(String dose) {
        doseField.sendKeys(dose);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay selectDoseUnit(String doseUnit) {
       // getLightningInput(parent, "Dose [Unit]").setValue(doseUnit);
        selectItem(parent,"Dose [Unit]",doseUnit);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay selectRouteOfAdministration(String route) {
        getLightningInput(parent, "Route of Administration").setValue(route);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay selectFrequency(String frequency) {
        getLightningInput(parent, "Frequency").setValue(frequency);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public IDosageOverlay selectParentRouteOfAdministration(String route) {
        getLightningInput(parent, "Parent Route of Administration").setValue(route);
        return CaseIntakePageFactory.getDosageOverlay();
    }

    @Override
    public void saveDosageInformation() {
        saveButton.execute(jsClick());
        parent.shouldHave(Condition.disappear, Duration.ofSeconds(60));
        waitForHTML();
    }

    @Override
    public void cancelDosageInformation() {
        cancelButton.execute(jsClick());
        parent.shouldHave(Condition.disappear, Duration.ofSeconds(60));
        waitForHTML();
    }
    public void selectItem(SelenideElement parent, String comboboxName, String item){
        SelenideElement comboboxInput = $x("//label[text()='" + comboboxName + "']").parent().$x(".//input");
        comboboxInput.shouldBe(visible,Duration.ofSeconds(100)).shouldBe(enabled,Duration.ofSeconds(30));
        comboboxInput.scrollIntoView(true);
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }
    @Override
    public IDosageOverlay closeDosageInfo(){
        closeDosageInformation.shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getDosageOverlay();
    }
    @Override
    public IDosageOverlay verifyDosage(String recordName){
        dosage.shouldBe(visible,Duration.ofSeconds(30)).shouldHave(value(recordName));
        return CaseIntakePageFactory.getDosageOverlay();
    }
    @Override
    public IDosageOverlay verifyROA(String recordName){
        routeOfAdministration.shouldBe(visible,Duration.ofSeconds(30)).shouldHave(value(recordName));
        return CaseIntakePageFactory.getDosageOverlay();
    }
    @Override
    public IDosageOverlay verifyParentROA(String recordName){
        parentROA.shouldBe(visible,Duration.ofSeconds(30)).shouldHave(value(recordName));
        return CaseIntakePageFactory.getDosageOverlay();
    }
}
