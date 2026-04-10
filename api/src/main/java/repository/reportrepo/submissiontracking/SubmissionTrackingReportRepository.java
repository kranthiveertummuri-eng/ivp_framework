package repository.reportrepo.submissiontracking;

public class SubmissionTrackingReportRepository {

    private SubmissionTrackingReportRepository() {
    }

    public static ISubmissionTrackingReportDataRepo getSubmissionTrackingReportRepository() {
        return ReportTemplate.INSTANCE_HOLDER;
    }


    private static class ReportTemplate {

        static final ISubmissionTrackingReportDataRepo INSTANCE_HOLDER = new TemplateSubmissionTrackingReportRepo();
    }
}