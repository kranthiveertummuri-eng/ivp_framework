package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.ICompanyDiagnosisOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class CompanyDiagnosisComponent implements ICompanyDiagnosisComponent {

    private final SelenideElement companyDiagnosisParent, companyDiagnosisRecord, reactionAsReportedFld;

    private By gridParent;
    private SelenideElement parent;
    private Grid grid;

    public CompanyDiagnosisComponent(SelenideElement parent, By gridParent) {
        this.companyDiagnosisParent = parent.$x(".//span[contains(@id,'CSR_Company_Diagnosis__c')]");
        this.companyDiagnosisRecord = companyDiagnosisParent.$x(".//tbody//tr");
        this.parent = parent;
        this.gridParent = By.cssSelector("[id*='CSR_Company_Diagnosis__c'] div.slds-card");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
        this.reactionAsReportedFld = $x("//span[text() = 'Reaction As Reported']/following-sibling::div/lightning-formatted-text");
    }

    @Override
    public ICompanyDiagnosisOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(companyDiagnosisParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getCompanyDiagnosisOverlay();
    }

    @Override
    public ICompanyDiagnosisComponent verifyComponentExist() {
        waitForHTML();
        companyDiagnosisParent.scrollTo();
        waitForHTML();
        return CaseIntakePageFactory.getCompanyDiagnosisComponent(parent, gridParent);
    }

    @Override
    public ICompanyDiagnosisComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getCompanyDiagnosisComponent(parent, gridParent);
    }
}
