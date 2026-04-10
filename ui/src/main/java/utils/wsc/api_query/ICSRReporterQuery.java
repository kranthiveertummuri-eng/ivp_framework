package utils.wsc.api_query;

import com.sforce.soap.partner.sobject.SObject;

public interface ICSRReporterQuery {

    SObject getReporterWithNonEmptyContactInformation_JA();

    SObject getReporterWithNonEmptyQualificationInformation_JA();

    SObject getReporterWithNonEmptyInstitutionInformation_JA();

    SObject getReporterWithNonEmptyAddressInformation_JA();

    SObject getReporterWithNonEmptyPersonalInformation_JA();

    SObject getReporterWithNonEmpty_Title_City_PhoneNumber_Qualification_InstitutionId_fields_JA();

    String getReporterIdByEmailAddress(String emailAddress);

    String getPrimaryReporterIdByCaseNumber(String caseNumber);

    String getReporterIdByCaseNumber(String intakeNumber);
}
