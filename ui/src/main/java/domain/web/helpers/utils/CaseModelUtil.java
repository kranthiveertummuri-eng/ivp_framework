package domain.web.helpers.utils;

import data.enums.casesubmission.AcknowledgmentStatus;
import data.enums.casesubmission.Status;
import data.models.caseSubmission.LicenseModel;
import data.models.caseSubmission.ReportModel;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import static domain.web.pageobjects.components.caseSubmission.CaseGrid.CaseGridColumns.*;
import static domain.web.pageobjects.overlays.submissions.reportscheduler.ReportConfigurationOverlay.ReportConfigurationColumns.APPROVAL_REQUIRED;

public class CaseModelUtil {

    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("LLL d, yyyy");
    private static DateTimeFormatter dueDateFormatter = DateTimeFormatter.ofPattern("LLL dd, yyyy");

    public static Map<String, String> getReportModelWithoutStatusNew(ReportModel reportModel) {
        Map<String, String> result = new HashMap<>();
        Optional.ofNullable(reportModel.getProduct()).ifPresent(r -> result.put(PRODUCT.getColumn(), r));
//        Optional.ofNullable(reportModel.getLicense()).ifPresent(r -> result.put(LICENSE.getColumn(), r));
        Optional.ofNullable(reportModel.getReportForm()).ifPresent(r -> result.put(REPORT_FORM.getColumn(), r));
        Optional.ofNullable(reportModel.getReportDateTransmitted())
                .ifPresent(r -> result.put(TRANSMITTED_DATE.getColumn(), r.format(formatter)));
        Optional.ofNullable(reportModel.getSubmitted())
                .ifPresent(r -> result.put(SUBMITTED.getColumn(), r.format(formatter)));
        // Optional.ofNullable(reportModel.getAckId()).ifPresent(r -> result.put(ACK_ID.getColumn(), r));
        Optional.ofNullable(reportModel.getDestination()).ifPresent(r -> result.put(DESTINATION.getColumn(), r));
        return result;
    }

    public static Map<String, String> getReportModelNew(ReportModel reportModel, Status status) {
        Map<String, String> result = new HashMap<>();
        Optional.ofNullable(reportModel.getProduct()).ifPresent(r -> result.put(PRODUCT.getColumn(), r));
        Optional.ofNullable(reportModel.getFollowUp())
                .ifPresent(r -> result.put(INITIAL_FUP.getColumn(), r.getCaseVersion()));
//        Optional.ofNullable(reportModel.getLicense()).ifPresent(r -> result.put(LICENSE.getColumn(), r));
        Optional.ofNullable(reportModel.getReportForm()).ifPresent(r -> result.put(REPORT_FORM.getColumn(), r));
        Optional.ofNullable(reportModel.getReportDateTransmitted())
                .ifPresent(r -> result.put(TRANSMITTED_DATE.getColumn(), r.format(formatter)));
        Optional.ofNullable(reportModel.getSubmitted())
                .ifPresent(r -> result.put(SUBMITTED.getColumn(), r.format(formatter)));
        // Optional.ofNullable(reportModel.getAckId()).ifPresent(r -> result.put(ACK_ID.getColumn(), r));
        Optional.ofNullable(reportModel.getDestination()).ifPresent(r -> result.put(DESTINATION.getColumn(), r));
        Optional.ofNullable(reportModel.getStatus()).ifPresent(r -> result.put(STATUS.getColumn(), status.getStatus()));
        return result;
    }

    public static Map<String, String> getReportModelNew(ReportModel reportModel) {
        Map<String, String> result = new HashMap<>();
        Optional.ofNullable(reportModel.getProduct()).ifPresent(r -> result.put(PRODUCT.getColumn(), r));
        Optional.ofNullable(reportModel.getReportForm()).ifPresent(r -> result.put(REPORT_FORM.getColumn(), r));
        Optional.ofNullable(reportModel.getApprovalRequirementText()).ifPresent(r -> result.put(APPROVAL_REQUIRED.getColumn(), r.toString()));
        Optional.ofNullable(reportModel.getSubmitted())
                .ifPresent(r -> result.put(SUBMITTED.getColumn(), r.format(formatter)));
        Optional.ofNullable(reportModel.getDestination()).ifPresent(r -> result.put(DESTINATION.getColumn(), r));
        Optional.ofNullable(reportModel.getFollowUp())
                .ifPresent(r -> result.put(INITIAL_OR_FU_DATE.getColumn(), r.getCaseVersion()));
        return result;
    }


}