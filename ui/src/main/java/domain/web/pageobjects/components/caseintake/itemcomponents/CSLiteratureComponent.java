package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ILiteratureOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ILiteratureFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.*;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByAttributeName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class CSLiteratureComponent implements ICSLiteratureComponent, ExpandableSection {

    private final IIntakePageSimilarComponent literatureComponent;

    private final SelenideElement literatureParent, newBtn, expandCsrSection, editBtn, deleteBtn;

    public CSLiteratureComponent(SelenideElement parent, By gridParent) {
        this.literatureParent = parent.$x(".//span[contains(@id,'CSR_Literature')]");
        this.literatureComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Literature", gridParent);
        this.newBtn = literatureParent.$x(".//button[@title='" + NEW.getName() + "' or text()='New']");
        this.editBtn = literatureParent.$$("h2").find(matchText("Literature" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteBtn = literatureParent.$$("h2").find(matchText("Literature" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", DELETE.getName().toLowerCase()));
        this.expandCsrSection = literatureParent.$$("h2").find(text("Literature")).closest("span[contains(@class,'CSR_Grid')]").$x("div//button" );
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    @Override
    public ILiteratureOverlay openLiteratureOverlay() {
        waitForHTML();
        literatureComponent.clickNew();
        return CaseIntakePageFactory.getLiteratureOverlay();
    }

    @Override
    public ICSLiteratureComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(newBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getLiteratureComponent();
    }

    @Override
    public ICSLiteratureComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(literatureParent, EDIT), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getLiteratureComponent();
    }

    @Override
    public ICSLiteratureComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        expandSection();
        verifyElementDisplayed(getButtonByAttributeName(literatureParent, DELETE), isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getLiteratureComponent();
    }

    @Override
    public ILiteratureFullView openRelatedRecord(Row row) {
        expandSection();
        literatureComponent.clickRowLink(row);
        return CaseIntakePageFactory.getLiteratureFullView();
    }
}
