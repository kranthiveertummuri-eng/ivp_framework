package utils.wsc;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.ParentComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.BusinessUnit;

import java.util.Calendar;
import java.util.Date;

public interface IAPIUpdate {
    IAPIUpdate changeCaseOwner(String caseId, AppUser newOwner);

    IAPIUpdate changeInboxOwner(String inboxId, AppUser newOwner);
    IAPIUpdate changeInboxOwner(String inboxId, AppUser newOwner, AppUser queryUser);

    IAPIUpdate changeIntakeOwner(String inboxId, AppUser newOwner);
    IAPIUpdate changeIntakeOwner(String inboxId, AppUser newOwner, AppUser queryUser);

    IAPIUpdate changeCase(CaseComponentModel caseComponentModel, AppUser user);

    IAPIUpdate changeUnblindingUser(String productId, AppUser newUnblindingUser);

    IAPIUpdate changeUnblindingDate(String productId, Date date);

    IAPIUpdate changeNarrativeSupplement(String caseId, String narrativeSupplementText);

    IAPIUpdate changeEventProductAssessmentCausality(String caseId, String productName, String eventPT, String reporterCausality, String companyCausality, String reporterCausalitySource, String companyCausalitySource);

    IAPIUpdate changeCaseNarrative(String caseId, String caseNarrative);

    IAPIUpdate updateReporter(ReportersComponentModel reportersComponentModel);
    IAPIUpdate updatePatient(PatientComponentModel patientComponentModel);
    IAPIUpdate changeBusinessUnit(AppUser user, BusinessUnit businessUnit);

    IAPIUpdate changeMRDDateForCase(String caseId, Calendar dateToUpdate, AppUser user);

    IAPIUpdate updateCausalityAssesssment(String intakeNumber, AppUser userModel);

    IAPIUpdate updateListedness(String caseNumber, AppUser userModel);
    IAPIUpdate updateListedness(String caseNumber, String listednessValue, String justification, String justificationText, AppUser userModel);

    IAPIUpdate changeReportStatus(String reportId, String reportStatus, AppUser userModel);
}
