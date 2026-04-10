package data.models.caseSubmission.builders;



import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.VersionModel;

import java.util.ArrayList;

public class CaseModelBuilder {

    private final CaseModel caseModel = new CaseModel();

    public CaseModelBuilder() {
        caseModel.setVersions(new ArrayList<>());
    }

    public CaseModelBuilder caseID(String id) {
        caseModel.setCaseID(id);
        return this;
    }

    public CaseModelBuilder caseNumber(String caseNumber) {
        caseModel.setCaseNumber(caseNumber);
        return this;
    }

    public CaseModelBuilder caseCountry(String caseCountry) {
        caseModel.setCaseCountry(caseCountry);
        return this;
    }

    public CaseModelBuilder version(VersionModel versionModel) {
        caseModel.getVersions().add(versionModel);
        return this;
    }

    public CaseModel build() {
        return caseModel;
    }
}
