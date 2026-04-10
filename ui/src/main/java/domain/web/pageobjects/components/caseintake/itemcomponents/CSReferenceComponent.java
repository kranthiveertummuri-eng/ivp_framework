package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.*;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseReferenceTestOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.ReferenceComponentModel;
import org.openqa.selenium.By;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.NoSuchElementException;

import static com.codeborne.selenide.Condition.*;
import static data.enums.caseintake.Button.EDIT;
import static data.enums.caseintake.Button.NEW;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;

public class CSReferenceComponent implements ICSReferenceComponent, ExpandableSection {

    private final IIntakePageSimilarComponent caseEventComponent;
    private final ElementsCollection deleteBtn, allRows;
    private SelenideElement addCaseLinkBtn, referenceParent, editBtn, viewAllButton, expandCsrSection;
    private Grid grid;
    private By gridParent;
    private String referenceIdFormat, referenceTypeFormat;

    public CSReferenceComponent(SelenideElement parent, By gridParent) {
        this.referenceParent = parent.$x(".//span[contains(@id,'CSR_Reference')]");
        this.caseEventComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "References", gridParent);
        this.addCaseLinkBtn = referenceParent.$$x(".//button").findBy(exactText("Add Case Link"));
        this.editBtn = referenceParent.$$("h2").find(matchText("References" + ".*")).closest("span[contains(@class,'CSR_Grid')]").$$("button").findBy(attribute("name", EDIT.getName().toLowerCase()));
                //$x(".//button").findBy(attribute("name", EDIT.getName().toLowerCase()));
        this.deleteBtn = referenceParent.$$x(".//button").filter(attribute("name", "delete"));
        this.gridParent = gridParent;
        this.expandCsrSection = referenceParent.$x(".//h3/button");
        this.viewAllButton = referenceParent.$$("button").find(Condition.exactText("View All"));
        this.allRows = Selenide.$$x(".//span[contains(@id,'CSR_Reference')]//tr").filter(visible);
        this.referenceIdFormat = "./td//lightning-primitive-cell-factory[@data-label = 'Reference Id']//lightning-base-formatted-text[text()='%s']";
        this.referenceTypeFormat = "./td//lightning-primitive-cell-factory[@data-label = 'Type']//lightning-base-formatted-text[text()='%s']";
        grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
    }

    @Override
    public ICaseReferenceTestOverlay openCaseReferenceOverlay() {
        addCaseLinkBtn.execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay clickNewButton() {
        waitForHTML();
        getButtonByName(referenceParent, NEW).shouldBe(Condition.enabled).execute(jsClick());
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICaseReferenceTestOverlay clickEditButton() {
        editBtn.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getCaseReferenceTestOverlay();
    }

    @Override
    public ICSReferenceComponent clickViewAll() {
        expandSection();
        waitForHTML();
        viewAllButton.shouldHave(visible).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getReferenceComponent(referenceParent, gridParent);
    }

    @Override
    public ICSReferenceComponent verifyReferenceIsShown(ReferenceComponentModel referenceModel) {
        SelenideElement rowByReferenceID = getRowByReferenceID(referenceModel.getReferenceId());
        rowByReferenceID.$x(String.format(referenceTypeFormat, referenceModel.getType())).shouldHave(visible);
        return CaseIntakePageFactory.getReferenceComponent(referenceParent, gridParent);
    }

    @Override
    public SelenideElement expandSectionButton() {
        return expandCsrSection;
    }

    private SelenideElement getRowByReferenceID(final String referenceID) {
        return new ArrayList<>(allRows.shouldHave(CollectionCondition.sizeGreaterThan(1), TimeUtils.TIMEOUT_XL))
                .stream()
                .filter(el -> el.$x(String.format(referenceIdFormat, referenceID)).isDisplayed())
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("No reference found" + referenceID));
    }
}
