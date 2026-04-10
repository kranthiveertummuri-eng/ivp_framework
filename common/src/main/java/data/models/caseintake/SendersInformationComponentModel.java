package data.models.caseintake;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@EqualsAndHashCode
@ToString
public class SendersInformationComponentModel {
    private String senderType;
    private String senderOrganization;
    private String personResponsibleForSendingReport;
    private String senderDepartment;
    private String senderTitle;
    private String senderGivenName;
    private String senderMiddleName;
    private String senderFamilyName;
    private String senderStreetAddress;
    private String senderCity;
    private String senderState;
    private String senderPostCode;
    private String senderCountryCode;
    private String senderTelephone;
    private String senderFax;
    private String senderEmailAddress;
}
