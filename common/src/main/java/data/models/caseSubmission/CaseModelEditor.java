
package data.models.caseSubmission;

import data.models.caseSubmission.builders.CaseModelBuilder;
import data.models.caseSubmission.builders.VersionModelBuilder;

import java.util.function.Predicate;

public final class CaseModelEditor {
    private CaseModel caseModel;

    public CaseModelEditor(CaseModel caseModel) {
        this.caseModel = caseModel;
    }

    public CaseModel getEditedModel() {
        return caseModel;
    }

    public CaseModelEditor addReportParameter(VersionModel versionModel,
                                              ReportModel reportModel) {

        CaseModelBuilder caseBuilder = new CaseModelBuilder()
                .caseNumber(caseModel.getCaseNumber());

        moveVersions(caseModel, caseBuilder, version -> !version.equals(versionModel));

        VersionModelBuilder versionModelBuilder = new VersionModelBuilder()
                .version(versionModel.getVersion());

        moveReportParameters(versionModel, versionModelBuilder, reportParameter -> !reportParameter.equals(reportModel));

        versionModelBuilder.report(reportModel);

        caseBuilder.version(versionModelBuilder.build());
        caseModel = caseBuilder.build();
        return this;
    }

    public CaseModelEditor deleteReportParameter(VersionModel versionModel,
                                                 ReportModel reportModel) {

        CaseModelBuilder caseBuilder = new CaseModelBuilder();
        caseBuilder.caseNumber(caseModel.getCaseNumber());
        moveVersions(caseModel, caseBuilder, version -> !version.equals(versionModel));

        VersionModelBuilder versionModelBuilder = new VersionModelBuilder();

        versionModelBuilder.version(versionModel.getVersion());

        versionModel.getReports().forEach(report -> {
            if (!report.equals(reportModel)) {
                if (report.getId() > reportModel.getId()) {
                    report.setId(report.getId() - 1);
                }
                versionModelBuilder.report(report);
            }
        });

        caseBuilder.version(versionModelBuilder.build());

        caseModel = caseBuilder.build();
        return this;
    }

    private static void moveReportParameters(VersionModel versionModel, VersionModelBuilder versionModelBuilder, Predicate<ReportModel> predicate) {
        versionModel.getReports().forEach(reportParameter -> {
            if (predicate.test(reportParameter)) {
                versionModelBuilder.report(reportParameter);
            }
        });
    }

    private static void moveVersions(CaseModel caseModel, CaseModelBuilder caseBuilder, Predicate<VersionModel> predicate) {
        caseModel.getVersions().forEach(version -> {
            if (predicate.test(version)) {
                caseBuilder.version(version);
            }
        });
    }
}

