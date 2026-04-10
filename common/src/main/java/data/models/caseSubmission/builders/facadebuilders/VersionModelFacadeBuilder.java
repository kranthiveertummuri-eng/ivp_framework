package data.models.caseSubmission.builders.facadebuilders;

import data.models.caseSubmission.LicenseModel;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.VersionModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VersionModelFacadeBuilder {
    final CaseFacadeBuilder caseBuilder;
    private final List<ReportModel> reports = new ArrayList<>();
    private final List<LicenseModel> licenses = new ArrayList<>();
    final VersionModel versionModel = new VersionModel();

    VersionModelFacadeBuilder(CaseFacadeBuilder caseBuilder) {
        this.caseBuilder = caseBuilder;
    }

    public VersionModelFacadeBuilder version(String version) {
        versionModel.setVersion(version);
        return this;
    }

    public VersionModelFacadeBuilder versionName(String versionName){
        versionModel.setVersionName(versionName);
        return this;
    }

    public ReportModelFacadeBuilder addReport() {

        return new ReportModelFacadeBuilder(this);
    }

    public LicenseModelFacadeBuilder addLicense() {
        return new LicenseModelFacadeBuilder(this);
    }

    VersionModelFacadeBuilder setReports(ReportModel report) {
        reports.add(report);
        return this;
    }

    VersionModelFacadeBuilder setLicenses(LicenseModel license) {
        licenses.add(license);
        return this;
    }

    public CaseFacadeBuilder buildVersion() {
        versionModel.setReports(Collections.unmodifiableList(reports));
        versionModel.setLicenses(Collections.unmodifiableList(licenses));
        caseBuilder.setVersion(versionModel);
        return caseBuilder;
    }
}