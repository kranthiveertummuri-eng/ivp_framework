package repository.reportrepo;

public class CommonReportRepository {

    private CommonReportRepository() {
    }

    public static ITemplateCommonReportRepo getReportRepository() {
        return ReportTemplate.INSTANCE_HOLDER;
    }


    private static class ReportTemplate {

        static final ITemplateCommonReportRepo INSTANCE_HOLDER = new TemplateCommonReportRepo();
    }
}