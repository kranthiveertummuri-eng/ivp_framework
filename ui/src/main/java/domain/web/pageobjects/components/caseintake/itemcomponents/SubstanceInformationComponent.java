package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.EDIT;
import static utils.JavaScriptFunction.waitForHTML;

public class SubstanceInformationComponent implements ISubstanceInformationComponent {

    private final SelenideElement substanceInformation, substanceInformationRecords, expandCsrSection, editButton, parent;
    private By gridParent;
    private final IIntakePageSimilarComponent substanceInformationComponent;

    public SubstanceInformationComponent(SelenideElement parent, By gridParent) {
        this.substanceInformation = parent.$x(".//span[contains(@id,'CSR_Prod_Substance__c')]");
        this.parent = parent;
        this.substanceInformationComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Substance Information", gridParent);
        this.gridParent = By.cssSelector("[id*='CSR_Prod_Substance__c'] div.slds-card");
        this.editButton = substanceInformation.$$("h2").find(matchText("Substance Information" + ".*")).closest("span[contains(@id,'CSR_Prod_Indication__c')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.expandCsrSection = substanceInformation.$$("h2").find(text("Substance Information")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
        this.substanceInformationRecords = substanceInformation.$x(".//table//tbody");
    }
    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

   @Override
    public ISubstanceInformationComponent verifySubstanceInformationRecords(int records) {
    waitForHTML();
    if (!editButton.exists()){
        expandCsrSection.shouldBe(visible, Duration.ofSeconds(60));
        expandSection();
    }
    waitForHTML();
    List<SelenideElement> TotalRowsList = substanceInformationRecords.$$(By.tagName("tr"));
    Assert.assertEquals(TotalRowsList.size(), records, "Row Size is not same");
    return CaseIntakePageFactory.getSubstanceInformationComponent(parent, gridParent);
}
}
