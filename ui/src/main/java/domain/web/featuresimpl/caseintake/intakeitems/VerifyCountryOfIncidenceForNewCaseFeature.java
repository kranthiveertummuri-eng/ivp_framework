package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class VerifyCountryOfIncidenceForNewCaseFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final CaseComponentModel caseOverviewModel;
    private IIntakeItemRecordPage page;
    private ICaseOverviewComponent caseOverviewComponent;
    private boolean isInvalidJustificationEnabled;
    private boolean isCaseDescriptionEnabled;

    public VerifyCountryOfIncidenceForNewCaseFeature(InboxComponentModel model, CaseComponentModel caseOverviewModel, boolean isInvalidJustificationEnabled, boolean isCaseDescriptionEnabled) {
        this.model = model;
        this.caseOverviewModel = caseOverviewModel;
        this.isInvalidJustificationEnabled = isInvalidJustificationEnabled;
        this.isCaseDescriptionEnabled = isCaseDescriptionEnabled;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        caseOverviewComponent = page.getCaseOverviewComponent().edit();
        if (Objects.nonNull(caseOverviewModel.getInvalidJustification()))
            caseOverviewComponent.verifyInvalidJustificationEnabled(isInvalidJustificationEnabled);
        if (Objects.nonNull(caseOverviewModel.getInvalidCaseDescription()))
            caseOverviewComponent.verifyInvalidCaseDescriptionEnabled(isCaseDescriptionEnabled);
        caseOverviewComponent.cancel();
    }
}