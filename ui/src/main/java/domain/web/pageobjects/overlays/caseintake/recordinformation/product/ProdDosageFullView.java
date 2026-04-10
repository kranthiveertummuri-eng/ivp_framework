package domain.web.pageobjects.overlays.caseintake.recordinformation.product;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;

import static com.codeborne.selenide.Selenide.$x;

public class ProdDosageFullView implements IProdDosageFullView {

    private final String fieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-text";

    private final SelenideElement parent = $x(".//div[contains(@class, 'CSRForm')][.//p[contains(@id, 'CSR_Prod_Drug_Dosage')]]");
    private final SelenideElement closeSection = Selenide.$$x(".//li//button[@type='button' and starts-with(@title,'Close')]").filter(Condition.visible).last();
    private final GridComponent gridComponent = new GridComponent(parent);
    private final FullViewComponent fullViewComponent = new FullViewComponent("CSR_Prod_Drug_Dosage");

    @Override
    public IProdDosageFullView verifyStartDate(String startDate) {
        Assert.assertEquals(fullViewComponent.getFieldText("Start Date"), startDate.toUpperCase());
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyEndDate(String endDate) {
        Assert.assertEquals(fullViewComponent.getFieldText("End Date"), endDate.toUpperCase());
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyDurationDrugAdministration(String value) {
        Assert.assertTrue(fullViewComponent.getNumberFieldText("Duration of Drug Administration").replaceAll(",", "").startsWith(value));
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyDurationDrugAdministrationUnit(String value) {
        Assert.assertEquals(getFieldText("Duration of Drug Administration [Unit]"), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyDosage(String value) {
        Assert.assertEquals(Selenide.$x(".//lightning-output-field//*[contains(text(), 'Dosage')]/..//lightning-formatted-text").getText(), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyDose(String value) {
        Assert.assertTrue(fullViewComponent.getNumberFieldText("Dose").replaceAll(",", "").startsWith(value));
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyDoseUnit(String value) {
        Assert.assertEquals(getFieldText("Dose [Unit]"), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyHomeInfusion(String value) {
        Assert.assertEquals(getFieldText("Home Infusion"), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyFrequency(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Frequency"), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyRouteAdministration(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Route of Administration"), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyParentRoute(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText("Parent Route of Administration"), value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public IProdDosageFullView verifyBatchNumber(String value) {
        gridComponent.checkIfRowWithTextExists("Batch Information", value);
        return CaseIntakePageFactory.getDosageFullView();
    }

    @Override
    public void closeRecordTab() {
        closeSection.shouldHave(Condition.visible).execute(JavaScriptFunction.jsClick());
    }

    private String getFieldText(final String fieldName) {
        return parent.$x(String.format(fieldFormat, fieldName)).getText();
    }
}
