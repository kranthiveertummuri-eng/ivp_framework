package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.CaseClassificationValues;
import data.enums.caseintake.ItemsCategory;
import data.models.CaseClassificationModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class VerifyCICaseClassificationFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private List<CaseClassificationValues> dropDownValues;
    private CaseClassificationModel ccModel;

    public VerifyCICaseClassificationFeature(InboxComponentModel model, List<CaseClassificationValues> dropDownValues, CaseClassificationModel ccModel) {
        this.model = model;
        this.dropDownValues = dropDownValues;
        this.ccModel=ccModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if(ccModel.isSelectAll()) {
            page.getCaseOverviewComponent()
                    .edit()
                    .selectAllCaseClassification()
                    .save();
            page.getCaseOverviewComponent().verifyCaseClassification(dropDownValues);
        }
        if(ccModel.isDeselectAll()) {
            page.getCaseOverviewComponent()
                    .edit()
                    .deSelectAllCaseClassification()
                    .save();
        }
        if (ccModel.isSelectValues()) {
            page.getCaseOverviewComponent()
                    .edit();
            page.getCaseOverviewComponent()
                    .selectCaseClassification(dropDownValues)
                    .save();
        }
        if(ccModel.isVerifyValues()) {
            page.getCaseOverviewComponent().verifyCaseClassification(dropDownValues);
        }
    }
}