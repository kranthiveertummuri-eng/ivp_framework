package data.models.caseSubmission.builders.facadebuilders;


import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.VersionModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CaseFacadeBuilder {

    private final List<VersionModel> versions = new ArrayList<>();

    final CaseModel caseModel = new CaseModel();

    public CaseFacadeBuilder(String caseId) {
        caseModel.setCaseNumber(caseId);
    }

    public VersionModelFacadeBuilder addVersion() {
        return new VersionModelFacadeBuilder(this);
    }

    CaseFacadeBuilder setVersion(VersionModel version) {
        versions.add(version);
        return this;
    }

    public CaseModel build() {
        caseModel.setVersions(Collections.unmodifiableList(versions));
        return caseModel;
    }
}