package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.StudyComponentModel;

import java.util.List;

public class VerifyStudyGroupsСodingValueFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final List<String> columns;
    private IIntakeItemRecordPage page;
    private StudyComponentModel studyModel;

    public VerifyStudyGroupsСodingValueFeature(InboxComponentModel model, StudyComponentModel studyModel, List<String> columns) {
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
        page.getStudyGroupsComponent().verifyTableColumns(columns)
                .openRelatedRecord(Row.builder().build())
                .verifyHierarchyFields(studyModel.getIsCoded());
        page.closeLastWindow();
    }
}