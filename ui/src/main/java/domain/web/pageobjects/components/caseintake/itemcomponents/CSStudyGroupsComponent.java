package domain.web.pageobjects.components.caseintake.itemcomponents;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ex.ElementNotFound;
import domain.web.pageobjects.components.caseintake.GridLocatorProvider;
import domain.web.pageobjects.components.caseintake.IIntakePageSimilarComponent;
import domain.web.pageobjects.components.grid.Grid;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ICaseStudyGroupFullView;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.By;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static utils.JavaScriptFunction.waitForHTML;

public class CSStudyGroupsComponent implements ICSStudyGroupsComponent {

    private final IIntakePageSimilarComponent studyComponent;
    private final SelenideElement studyParent, studyRecord;
    private Grid grid;

    public CSStudyGroupsComponent(SelenideElement parent, By gridParent) {
        this.studyParent = parent.$x(".//span[contains(@id,'CSR_Study_Product_Group__c')]");
        this.studyComponent = CaseIntakePageFactory.getWrappedIntakePageComponent(parent, "Study", gridParent);
        this.studyRecord = studyParent.$x(".//tbody//tr");
        this.grid = new Grid(GridLocatorProvider.getComponentGrid(), gridParent);
    }

    @Override
    public IStudyOverlay openStudyGroupOverlay() {
        try {
            studyComponent.clickNew();
        } catch (ElementNotFound e) {
            studyComponent.clickEditButton();
        }
        waitForHTML();
        return CaseIntakePageFactory.getStudyOverlay();
    }

    @Override
    public ICSStudyGroupsComponent verifyTableColumns(List<String> columns) {
        grid.verifyColumns(columns);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord().getStudyGroupsComponent();
    }

    @Override
    public ICSStudyGroupsComponent verifyCodedStatus(Row row, boolean isValid) {
        String status = isValid ? "product_encoded" : "product_not_encoded";
        String cellValue = grid.getTextFromCellElement(row, "Encoding");
        assertEquals(cellValue, status, "Event has wrong coded status!");
        return this;
    }

    @Override
    public ICaseStudyGroupFullView openRelatedRecord(Row row) {
        studyComponent.clickRowLink(row);
        return CaseIntakePageFactory.getCaseStudyGroupFullView();
    }
}
