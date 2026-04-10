package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;
import org.openqa.selenium.By;

import java.util.List;

public class VerifyStudyСodingValueFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<String> columns;
    private IIntakeItemRecordPage page;
    private StudyComponentModel studyModel;

    public VerifyStudyСodingValueFeature(InboxComponentModel model, StudyComponentModel studyModel, List<String> columns) {
        this.model = model;
        this.columns = columns;
        this.studyModel = studyModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getStudyComponent().verifyTableColumns(columns)
                .verifyCodedStatus(getRow(), studyModel.getIsCoded());
        page.getStudyComponent().openRelatedRecord(getRow())
                .verifyHierarchyFields(studyModel.getIsCoded());
        page.closeLastWindow();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        return row.cell(Cell.builder()
                .columnName("Protocol ID")
                .type(CellType.CONTENT)
                .value(studyModel.getProtocolId())
                .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                .build())
                .build();
    }
}