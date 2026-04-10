package domain.web.featuresimpl.caseintake.changeBU;

import data.constans.UIStrings;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyBUChangeHistoryValuesFeature extends IntakeRecordBaseFeature implements Feature {

    private final BusinessUnitChangeHistoryComponentModel buChangeHistoryModel;
    private final static int MAX_TIME_DIFFERENCE = 5;

    public VerifyBUChangeHistoryValuesFeature(BusinessUnitChangeHistoryComponentModel buChangeHistoryModel) {
        this.buChangeHistoryModel = buChangeHistoryModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .waitUntilLoaded()
                .verifyOrderOfColumnsInBusinessUnitChangeHistoryGrid(getExpectedColumns())
                .verifyBUChangeHistoryOriginBU(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getOriginBusinessUnit())
                .verifyBUChangeHistoryTargetBU(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getTargetBusinessUnit())
                .verifyBUChangeHistoryAssignedBy(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getAssignedBy())
        .verifyBUChangeHistoryJustification(buChangeHistoryModel.getJustification());
    }

    private List<String> getExpectedColumns() {
        return List.of(
                UIStrings.DATE_TIME,
                UIStrings.ORIGIN_BUSINESS_UNIT,
                UIStrings.TARGET_BUSINESS_UNIT,
                UIStrings.ASSIGNED_BY,
                UIStrings.JUSTIFICATION);
    }
}