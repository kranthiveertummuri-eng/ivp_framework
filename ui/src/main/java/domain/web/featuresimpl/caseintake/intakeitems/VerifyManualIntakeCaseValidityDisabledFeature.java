package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.CaseValidity;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import data.models.caseintake.CaseComponentModel;
import data.dto.CaseValidityVerificationDto;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.List;

public class VerifyManualIntakeCaseValidityDisabledFeature extends VerifyManualIntakeInvalidCaseDescriptionFilledFeature implements Feature {

    private final InitialFollowUpComponentModel currentInitialFollowUpModel;
    private VerifyManualIntakeInvalidCaseDescriptionFilledFeature intakeInvalidCaseDescriptionFilledFeature;
    private IInboxItemsPage page;
    private ICaseOverviewComponent caseOverviewComponent;
    private List<CaseComponentModel> modelList;

    public VerifyManualIntakeCaseValidityDisabledFeature(InitialFollowUpComponentModel currentInitialFollowUpModel, List<CaseComponentModel> modelList) {
        this.currentInitialFollowUpModel = currentInitialFollowUpModel;
        this.intakeInvalidCaseDescriptionFilledFeature = new VerifyManualIntakeInvalidCaseDescriptionFilledFeature(currentInitialFollowUpModel, modelList);
        this.modelList = modelList;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        page.pageHeader()
                .clickNewIntake();
        fillInitialFields(currentInitialFollowUpModel);
        new IntakeManualCreationPage()
                .save()
                .verifyIntakePageDisplayed(true);

        caseOverviewComponent = new IntakeItemRecordPage().getCaseOverviewComponent();
        modelList.forEach(model -> {
            fillCaseOverview(model, caseOverviewComponent);
            verifyCaseOverviewIsEnabled(model, caseOverviewComponent);
        });
    }

    @Override
    protected CaseValidityVerificationDto getExpectedVerifyResult(CaseComponentModel caseOverviewModel) {
        if (caseOverviewModel.getCaseValidity() == CaseValidity.INVALID_CASE) {
            return new CaseValidityVerificationDto(true, false);
        }
        if (caseOverviewModel.getCaseValidity() != CaseValidity.INVALID_CASE) {
            return new CaseValidityVerificationDto(false, false);
        } else {
            return new CaseValidityVerificationDto(true, true);
        }
    }
}