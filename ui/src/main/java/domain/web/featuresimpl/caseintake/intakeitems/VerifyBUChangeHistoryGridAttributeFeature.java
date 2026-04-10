package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.models.caseintake.BusinessUnitChangeHistoryComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyBUChangeHistoryGridAttributeFeature extends IntakeRecordBaseFeature implements Feature {

    private final BusinessUnitChangeHistoryComponentModel buChangeHistoryModel;
    private final static int MAX_TIME_DIFFERENCE = 5;

    public VerifyBUChangeHistoryGridAttributeFeature(BusinessUnitChangeHistoryComponentModel buChangeHistoryModel) {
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
                .verifyBUChangeHistoryTargetBU(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getTargetBusinessUnit())
                .verifyBUChangeHistoryOriginBU(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getOriginBusinessUnit())
                .verifyBUChangeHistoryAssignedBy(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getAssignedBy())
                .verifyBUChangeHistoryDateTime(buChangeHistoryModel.getJustification(), buChangeHistoryModel.getDateTime(), MAX_TIME_DIFFERENCE);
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