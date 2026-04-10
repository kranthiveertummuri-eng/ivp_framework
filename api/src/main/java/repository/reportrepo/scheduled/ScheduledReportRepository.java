package repository.reportrepo.scheduled;

public class ScheduledReportRepository {

    private ScheduledReportRepository() {
    }

    public static IReportScheduledDataRepo getReportTemplateRepository() {
        return ReportTemplate.INSTANCE_HOLDER;
    }


    private static class ReportTemplate {

        static final IReportScheduledDataRepo INSTANCE_HOLDER = new TemplateScheduledReportRepo();
    }
}