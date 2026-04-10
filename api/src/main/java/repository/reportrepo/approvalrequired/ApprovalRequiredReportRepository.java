package repository.reportrepo.approvalrequired;

public class ApprovalRequiredReportRepository {

    private ApprovalRequiredReportRepository() {
    }

    public static IApprovalRequiredReportDataRepo getApprovalRequiredReportRepository() {
        return ReportTemplate.INSTANCE_HOLDER;
    }


    private static class ReportTemplate {

        static final IApprovalRequiredReportDataRepo INSTANCE_HOLDER = new TemplateApprovalRequiredReportRepo();
    }
}