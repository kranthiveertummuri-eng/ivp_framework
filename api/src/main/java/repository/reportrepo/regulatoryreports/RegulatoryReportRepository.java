package repository.reportrepo.regulatoryreports;

public class RegulatoryReportRepository {

    private RegulatoryReportRepository() {
    }

    public static RegulatoryReportDataRepo getRegulatoryReportRepository() {
        return ReportTemplate.INSTANCE_HOLDER;
    }

    private static class ReportTemplate {
        static final RegulatoryReportDataRepo INSTANCE_HOLDER = new TemplateRegulatoryReportRepo();
    }
}