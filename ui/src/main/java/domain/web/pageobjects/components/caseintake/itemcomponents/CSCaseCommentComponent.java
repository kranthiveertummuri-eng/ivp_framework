package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICaseCommentOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.exactText;
import static data.enums.caseintake.Button.NEW;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.SeleniumUtils.verifyElementsDisplayed;

public class CSCaseCommentComponent implements ICSCaseCommentComponent {

    private final IIntakePageSimilarComponent narrativeAndCaseCommentComponent;
    private final SelenideElement newBtn;
    private final ElementsCollection editBtn, deleteBtn;

    public CSCaseCommentComponent(SelenideElement parent, By gridParent) {
        SelenideElement commentParent = parent.$x(".//span[contains(@id,'CSR_Assessment')]");
        this.narrativeAndCaseCommentComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Narrative and Case Comments", gridParent);
        this.newBtn = commentParent.$$x(".//button").findBy(attribute("title",NEW.getName()));
        this.editBtn = commentParent.$$x(".//button").filter(attribute("name", "edit"));
        this.deleteBtn = commentParent.$$x(".//button").filter(attribute("name", "delete"));
    }

    @Override
    public ICaseCommentOverlay openNarrativeAndCaseCommentOverlay() {
        narrativeAndCaseCommentComponent.clickNew();
        return CaseIntakePageFactory.getCaseCommentOverlay();
    }

    @Override
    public ICSCaseCommentComponent verifyNewButtonDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(newBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseCommentComponent();
    }

    @Override
    public ICSCaseCommentComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        verifyElementsDisplayed(editBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseCommentComponent();
    }

    @Override
    public boolean isEditBtnDisplayed() {
        return editBtn.get(0).isDisplayed();
    }

    @Override
    public ICSCaseCommentComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        verifyElementsDisplayed(deleteBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getCaseCommentComponent();
    }
}
