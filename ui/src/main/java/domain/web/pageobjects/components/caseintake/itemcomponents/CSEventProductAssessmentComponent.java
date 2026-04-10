package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.attribute;
import static utils.SeleniumUtils.verifyElementsDisplayed;

public class CSEventProductAssessmentComponent implements ICSEventProductAssessmentComponent {
    private final IIntakePageSimilarComponent eventProductAssessmentComponent;
    private final ElementsCollection editBtn, deleteBtn;

    public CSEventProductAssessmentComponent(SelenideElement parent, By gridParent) {
        SelenideElement eventProductAssessmentParent = parent.$x(".//span[contains(@id,'CSR_Prod_Reaction')]");
        this.eventProductAssessmentComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Event-Product assessments", gridParent);
        this.editBtn = eventProductAssessmentParent.$$x(".//button").filter(attribute("name", "edit"));
        this.deleteBtn = eventProductAssessmentParent.$$x(".//button").filter(attribute("name", "delete"));
    }

    @Override
    public ICSEventProductAssessmentComponent verifyEditBtnDisplayed(boolean isDisplayed) {
        verifyElementsDisplayed(editBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getEventProductAssessmentComponent();
    }

    @Override
    public ICSEventProductAssessmentComponent verifyDeleteBtnDisplayed(boolean isDisplayed) {
        verifyElementsDisplayed(deleteBtn, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getEventProductAssessmentComponent();
    }

    @Override
    public ICSEventProductAssessmentComponent verifyRowPresent(Row row) {
        editBtn.get(0).scrollIntoView(false);
        eventProductAssessmentComponent.verifyIsRowPresent(row);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getEventProductAssessmentComponent();
    }
}
