package domain.web.featuresimpl.caseprocessing;

import data.picklists.CaseClassificationValues;
import data.enums.caseintake.ItemsCategory;
import data.models.CaseClassificationModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class VerifyCPCaseClassificationFeature extends CaseItemRecordBasePage implements Feature {

    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private List<CaseClassificationValues> dropDownValues;
    private CaseClassificationModel ccModel;

    public VerifyCPCaseClassificationFeature(InboxComponentModel model, List<CaseClassificationValues> dropDownValues, CaseClassificationModel ccModel) {
        this.model = model;
        this.dropDownValues = dropDownValues;
        this.ccModel=ccModel;
    }
    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        if(ccModel.isSelectAll()) {
            page.getCaseOverviewComponent()
                    .cpEdit()
                    .selectAllCaseClassification()
                    .save();
            page.getCaseOverviewComponent().verifyCaseClassification(dropDownValues);
        }
        if(ccModel.isDeselectAll()) {
            page.getCaseOverviewComponent()
                    .cpEdit()
                    .deSelectAllCaseClassification()
                    .save();
        }
        if (ccModel.isSelectValues()) {
            page.getCaseOverviewComponent()
                    .cpEdit();
            page.getCaseOverviewComponent()
                    .selectCaseClassification(dropDownValues)
                    .save();
        }
        if(ccModel.isVerifyValues()) {
            page.getCaseOverviewComponent().verifyCaseClassification(dropDownValues);
        }
    }
}