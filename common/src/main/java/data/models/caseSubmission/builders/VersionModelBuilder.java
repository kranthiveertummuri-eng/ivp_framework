package data.models.caseSubmission.builders;


import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.VersionModel;

import java.util.ArrayList;

public final class VersionModelBuilder {

    private VersionModel versionModel = new VersionModel();

    public VersionModelBuilder() {
        versionModel.setReports(new ArrayList<>());
    }

    public VersionModelBuilder version(String version){
        versionModel.setVersion(version);
        return this;
    }

    public VersionModelBuilder versionName(String versionName){
        versionModel.setVersionName(versionName);
        return this;
    }

    public VersionModelBuilder report(ReportModel report) {
        versionModel.getReports().add(report);
        return this;
    }

    public VersionModel build() {
        return versionModel;
    }
}