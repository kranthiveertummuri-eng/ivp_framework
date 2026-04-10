package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static utils.SeleniumUtils.verifyElementsDisplayed;

public class CSAttachmentComponent implements ICSAttachmentComponent {
    private final IIntakePageSimilarComponent attachmentComponent;
    private final ElementsCollection editBtn, deleteBtn;
    private final SelenideElement emptyTable;

    private final By gridParent = By.cssSelector("article[class$=AttachmentsWrapper]");
    private final Grid grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
    private  SelenideElement attachmentParent;

    public CSAttachmentComponent(SelenideElement parent, By gridParent) {
         attachmentParent = $x(".//article[contains(@class,'CSRAttachments')]");
        this.attachmentComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Attachments", gridParent);
        this.editBtn = attachmentParent.$$x(".//button").filter(attribute("name", "edit"));
        this.deleteBtn = attachmentParent.$$x(".//button").filter(attribute("name", "delete"));
        this.emptyTable = attachmentParent.$x(".//div[text() = 'No Attachments found.']");
    }

    @Override
    public ICSAttachmentComponent scrollTo() {
        attachmentParent.scrollTo();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getAttachmentComponent();
    }

    @Override
    public ICSAttachmentComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        verifyElementsDisplayed(editBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getAttachmentComponent();
    }

    @Override
    public ICSAttachmentComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        verifyElementsDisplayed(deleteBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getAttachmentComponent();
    }

    @Override
    public ICSAttachmentComponent verifyTableIsNotDisplayed() {
        emptyTable.shouldBe(visible);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getAttachmentComponent();
    }

    @Override
    public ICSAttachmentComponent isRowDisplayed(Row row, boolean isDisplayed) {
        if (isDisplayed) {
            grid.verifyRowPresent(row);
        } else {
            grid.verifyRowMissing(row);
        }
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getAttachmentComponent();
    }
}
