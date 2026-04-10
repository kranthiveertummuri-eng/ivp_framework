package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.*;

public class CSCaseReferenceComponent implements ICSCaseReferenceComponent, ExpandableSection {

    private final IIntakePageSimilarComponent caseReferenceComponent;
    private final SelenideElement referenceParent, addCaseLinkBtn, editBtn, deleteBtn, expandCsrSection;

    public CSCaseReferenceComponent(SelenideElement parent, By gridParent) {
        this.referenceParent = parent.$x(".//span[contains(@id,'CSR_Reference')]");
        this.caseReferenceComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "References", gridParent);
        this.addCaseLinkBtn = referenceParent.$x(".//button[@title='" + NEW.getName() + "' or text()='New']");
        this.editBtn = referenceParent.$$("h2").find(matchText("References" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteBtn = referenceParent.$$("h2").find(matchText("References" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = referenceParent.$$("h2").find(text("References")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public ICaseReferenceOverlay openCaseReferenceOverlay() {
        caseReferenceComponent.clickNew();
        return CaseIntakePageFactory.getCaseReferenceOverlay();
    }

    @Override
    public ICSCaseReferenceComponent verifyAddCaseLinkButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(addCaseLinkBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseReferenceComponent();
    }

    @Override
    public ICSCaseReferenceComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(referenceParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseReferenceComponent();
    }

    @Override
    public ICSCaseReferenceComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(referenceParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseReferenceComponent();
    }
}
