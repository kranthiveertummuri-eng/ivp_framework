package domain.web.featuresimpl.caseprocessing;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class VerifyCaseOverviewFieldsFeature extends CaseItemRecordBasePage implements Feature {

    private InboxComponentModel model;
    private CaseComponentModel caseOverviewModel;
    private IIntakeItemRecordPage page;
    private ICaseOverviewComponent<IntakeItemRecordPage> caseOverviewComponent;

    public VerifyCaseOverviewFieldsFeature(InboxComponentModel model, CaseComponentModel caseOverviewModel) {
        this.model = model;
        this.caseOverviewModel = caseOverviewModel;
    }

    @Override
    public void init() {
        page = openCaseItemRecordPage(ItemsCategory.ALL_CASES, model);
    }

    @Override
    public void execute() {
        caseOverviewComponent = page.getCaseOverviewComponent();
        if (Objects.nonNull(caseOverviewModel.getInvalidCaseDescription()))
            caseOverviewComponent.verifyInvalidCaseDescriptionFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCountryOfIncidence()))
            caseOverviewComponent.verifyCountryOfIncidenceFilled(caseOverviewModel.getCountryOfIncidence());
        if (Objects.nonNull(caseOverviewModel.getCaseType()))
            caseOverviewComponent.verifyCaseTypeFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseCategory()))
            caseOverviewComponent.verifyCaseCategoryFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getOtherSerious())) {
            caseOverviewComponent.verifyOtherSeriousCheckbox(caseOverviewModel.getOtherSerious());
        }
    }
}
