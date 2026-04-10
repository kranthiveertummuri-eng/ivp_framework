package domain.web.featuresimpl.whole_test.actinium;

import data.constans.UIStrings;
import data.models.caseintake.IntermediaryReporterComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.TestContext;

import java.util.List;

public class ELEM157735_Impl implements Feature {
    private final int intermediaryReportersCountBeforeDeletion = 2;
    private final int intermediaryReportersCountAfterDeletion = 1;
    private final IntermediaryReporterComponentModel intermediaryReporterComponentModel;
    private final List<String> intermediaryReportersGridColumns;
    private final String intermediaryReporterPartyToUpdate;
    private final IntermediaryReporterComponentModel intermediaryReporterComponentEmptyModel
            = IntermediaryReporterComponentModel.builder()
            .intermediaryReporterParty("")
            .build();

    public ELEM157735_Impl(IntermediaryReporterComponentModel intermediaryReporterComponentModel,
                           List<String> intermediaryReportersGridColumns,
                           String intermediaryReporterPartyToUpdate) {
        this.intermediaryReporterComponentModel = intermediaryReporterComponentModel;
        this.intermediaryReportersGridColumns = intermediaryReportersGridColumns;
        this.intermediaryReporterPartyToUpdate = intermediaryReporterPartyToUpdate;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyIntermediaryReportersIsLocatedRightBelowInitialFollowUpSection()
                .clickNewIntermediaryReporters()
                .selectIntermediaryReporterParty(intermediaryReporterComponentModel.getIntermediaryReporterParty())
                .selectIntermediarySourceParty(intermediaryReporterComponentModel.getIntermediarySourceParty())
                .selectReportToIntermediarySource(intermediaryReporterComponentModel.getReportToIntermediarySource())
                .selectReportToIntermediary(intermediaryReporterComponentModel.getReportToIntermediary())
                .clickSaveOnNewForm()
                .verifyOrderOfColumnsInIntermediaryReportersGrid(intermediaryReportersGridColumns)
                .verifyIntermediaryReporterPartyInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getIntermediaryReporterParty())
                .verifyReportToIntermediaryInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getReportToIntermediary())
                .verifyIntermediarySourcePartyInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getIntermediarySourceParty())
                .verifyReportToIntermediarySourceInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getReportToIntermediarySource())
                .clickIntermediaryReportersEditIcon(intermediaryReporterComponentModel.getCaseVersion())
                .selectIntermediaryReporterParty(intermediaryReporterPartyToUpdate)
                .clickSaveOnEditForm()
                .clickOkOnEditConfirmationPopUp()
                .verifyIntermediaryReporterPartyInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterPartyToUpdate)
                .verifyReportToIntermediaryInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getReportToIntermediary())
                .verifyIntermediarySourcePartyInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getIntermediarySourceParty())
                .verifyReportToIntermediarySourceInIntermediaryReportersGrid(intermediaryReporterComponentModel.getCaseVersion(), intermediaryReporterComponentModel.getReportToIntermediarySource())
                .clickNewIntermediaryReporters()
                .clickSaveOnNewForm()
                .verifyReorderButtonIsVisibleUnderIntermediaryReportersGrid()
                .verifyIntermediaryReportersCount(intermediaryReportersCountBeforeDeletion)
                .clickOnIntermediaryReporterInGridByIntermediaryReporterParty(intermediaryReporterComponentEmptyModel.getIntermediaryReporterParty())
                .verifyFullViewFormOpen()
                .navigateToCentralCsrTab(TestContext.getIntakeNumber())
                .clickIntermediaryReporterDeleteButton(intermediaryReporterComponentEmptyModel.getIntermediaryReporterParty())
                .clickContinue();
        UnifiedPageFactory.getCaseDetailsPage().verifyIntermediaryReportersCount(intermediaryReportersCountAfterDeletion);
        UnifiedPageFactory.getIntermediaryReportersFullView().verifyFullViewFormClose();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnIntermediaryReporterUnderCsrNavigationWidget()
                .verifyIntermediaryReporterGridIsDisplayed()
                .clickOnIntermediaryReporterInGridByIntermediaryReporterParty(UIStrings.CLICK_TO_VIEW)
                .verifyFullViewFormOpen();

    }
}
