package domain.web.pageobjects.components.caseintake;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.testng.Assert;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class CaseCompareComponent<T> implements ICaseCompareComponent<T> {
    private final T page;
    private final SelenideElement parent, saveButton, justificationDropdown, okButton, noRecordAvailableLabelCC, followUpReceived, followUp, createFollowUpButton;
    private final ElementsCollection allSectionAccordian;
    public CaseCompareComponent(SelenideElement parent, T page) {
        this.page = page;
        this.parent = parent;
        this.saveButton = parent.$$("button").findBy(text("Save"));
        this.okButton = parent.$$("button").findBy(text("OK"));
        this.justificationDropdown = parent.$x(".//button[@name='select']");
        this.noRecordAvailableLabelCC = parent.$x(".//div[@class='slds-grid']/child::div[text()='No Record Available']");
        this.followUpReceived = parent.$x(".//button[@data-iconlabel='Follow Up Received']");
        this.followUp =parent.$x(".//div[@id='FUList']//child::a[text()='Follow Up 1']");
        this.createFollowUpButton = parent.$x(".//lightning-button/button[@name='Create Follow up']");
        this.allSectionAccordian = $$x(".//lightning-accordion-section//button");
    }
    @Override
    public ICaseCompareComponent selectRelationship(String relationship){
        waitForSpinnerToDisappear(120000);
        Selenide.sleep(20000);
        SelenideElement select = parent.$x(".//button[@name='select']");
        SelenideElement select_relation = parent.$x(".//span[text()='" + relationship + "']");
        select.shouldBe(visible, Duration.ofSeconds(120)).execute(jsClick());
        select_relation.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent clickOnSaveButton() {
        saveButton.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent selectJustification(String justification) {
        waitForHTML();
        justificationDropdown.shouldBe(visible,Duration.ofSeconds(30)).execute(jsClick());
        SelenideElement justificationElement = $x(".//lightning-base-combobox-item//span[text() = '" + justification + "']");
        justificationElement.execute(jsClick());
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent clickOkButton(){
        okButton.shouldBe(visible,Duration.ofSeconds(10)).shouldBe(enabled,Duration.ofSeconds(10)).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent clickOnFollowUpReceivedNotification() {
        followUpReceived.shouldBe(visible, Duration.ofSeconds(100)).shouldBe(enabled, Duration.ofSeconds(100));
        if(followUpReceived.isEnabled()) {
            followUpReceived.execute(jsClick());
        }

        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent openCaseComparison() {
        followUp.shouldBe(visible, Duration.ofSeconds(30)).execute(jsClick());
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent expandAllSections() {
        waitForSpinnerToDisappear(180000);
        Selenide.sleep(40000);
        for (int i = 1; i < allSectionAccordian.size(); i++) {
            allSectionAccordian.get(i).execute(jsClick());
            waitForSpinnerToDisappear();
            Selenide.sleep(2000);
            if (noRecordAvailableLabelCC.exists()) {
                verifyNoDataAvailableColorCC();
            }
        }
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent verifyNoDataAvailableColorCC() {
        String color = parent.$x(".//div[@class='noDataIcon']").getCssValue("background-color");
        Assert.assertEquals(color, "rgba(245, 245, 171, 1)");
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent clickOnCreateFollowUp() {
        createFollowUpButton.scrollIntoView(true);
        createFollowUpButton.shouldBe(visible,Duration.ofSeconds(20)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
    @Override
    public ICaseCompareComponent clickOnFollowUpPopUpOk() {
        okButton.shouldBe(visible,Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, page);
    }
}
