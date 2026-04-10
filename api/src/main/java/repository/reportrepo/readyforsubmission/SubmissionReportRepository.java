package repository.reportrepo.readyforsubmission;

public class SubmissionReportRepository {

    private SubmissionReportRepository() {
    }

    public static ISubmissionReportDataRepo getSubmissionReportRepository() {
        return ReportTemplate.INSTANCE_HOLDER;
    }


    private static class ReportTemplate {

        static final ISubmissionReportDataRepo INSTANCE_HOLDER = new TemplateSubmissionReportRepo();
    }
}