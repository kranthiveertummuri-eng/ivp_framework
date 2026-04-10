package repository.e2b;

import helpers.Frequency;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.simpleframework.xml.*;
import org.simpleframework.xml.convert.Convert;
import util.e2b.*;


import java.util.Date;
import java.util.List;

@Setter
@Getter
@Default(required = false, value = DefaultType.FIELD)
@Root(name = "ichicsr", strict = false)
@ToString
public class Ichicsr implements Extractable {
    @Element(name = "ichicsrmessageheader", required = false)
    Ichicsrmessageheader ichicsrmessageheader;

    @Attribute(name = "lang", required = false)
    String lang;

    @ElementList(entry = "safetyreport", required = false, type = SafetyReport.class, inline = true)
    List<SafetyReport> safetyReport;

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class AttachedDocumentListExtension {
        @ElementList(entry = "attacheddocument", required = false, type = AttachedDocument.class, inline = true)
        List<AttachedDocument> attacheddocument;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class AttachedDocument {
        @Element(name = "mediatype", required = false)
        String mediatype;

        @Element(name = "content", required = false)
        String content;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Ichicsrmessageheader {

        @Element(name = "messagetype", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Type of information being transmitted", elementNumber = "M.1.1")
        @Convert(TypeOfInformationConverter.class)
        String messagetype;

        @Element(name = "messageformatversion", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Version number of Message Format", elementNumber = "M.1.2")
        String messageformatversion;

        @Element(name = "messageformatrelease", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Release number of the Message Format", elementNumber = "M.1.3")
        String messageformatrelease;

        @Element(name = "messagenumb", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Message Number", elementNumber = "M.1.4")
        String messagenumb;

        @Element(name = "messagesenderidentifier", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Message Sender Identifier", elementNumber = "M.1.5")
        String messagesenderidentifier;

        @Element(name = "messagereceiveridentifier", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Message Receiver Identifier", elementNumber = "M.1.6")
        String messagereceiveridentifier;

        @Element(name = "messagedate", required = false)
        @ElementInfo(section = ReportSection.MESSAGE_HEADER, elementName = "Message Date", elementNumber = "M.1.7b")
        String messagedate;

        @Element(name = "messagedateformat", required = false)
        @Convert(DateFormatConverter.class)
        String messagedateformat;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class SafetyReport {

        @Element(name = "safetyreportversion", required = false)
        String safetyreportversion;

        @Element(name = "safetyreportid", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Sender’s (Case) Safety Report Unique Identifier", elementNumber = "A.1.0.1")
        String safetyreportid;

        @Element(name = "occurcountry", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Identification of the country where the\nreaction/event occurred", elementNumber = "A.1.2")
        @Convert(CountryConverter.class)
        String occurcountry;

        @Element(name = "primarysourcecountry", required = false)
        @Convert(CountryConverter.class)
        String primarysourcecountry;

        @Element(name = "transmissiondateformat", required = false)
        @Convert(DateFormatConverter.class)
        String transmissiondateformat;

        @Element(name = "transmissiondate", required = false, type = Date.class)
        String transmissiondate;

        @Element(name = "reporttype", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Type of report", elementNumber = "A.1.4")
        @Convert(ReportTypeConverter.class)
        String reporttype;

        @ElementList(entry = "linkedreport", required = false, inline = true, type = LinkedReport.class)
        List<LinkedReport> linkedreports;

        @Element(name = "serious", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Serious", elementNumber = "A.1.5.1")
        @Convert(YesNoConverter.class)
        String serious;

        @Element(name = "seriousnessdeath", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Results in Death", elementNumber = "A.1.5.2")
        @Convert(YesNoConverter.class)
        String seriousnessdeath;

        @Element(name = "seriousnesslifethreatening", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Life Threatening", elementNumber = "A.1.5.2")
        @Convert(YesNoConverter.class)
        String seriousnesslifethreatening;

        @Element(name = "seriousnesshospitalization", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Caused / Prolonged Hospitalization", elementNumber = "A.1.5.2")
        @Convert(YesNoConverter.class)
        String seriousnesshospitalization;

        @Element(name = "seriousnessdisabling", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Disabling / Incapacitating", elementNumber = "A.1.5.2")
        @Convert(YesNoConverter.class)
        String seriousnessdisabling;

        @Element(name = "seriousnesscongenitalanomali", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Congenital Anomaly / Birth Defect", elementNumber = "A.1.5.2")
        @Convert(YesNoConverter.class)
        String seriousnesscongenitalanomali;

        @Element(name = "seriousnessother", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Other Medically Important Condition", elementNumber = "A.1.5.2")
        @Convert(YesNoConverter.class)
        String seriousnessother;

        @Element(name = "receivedate", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Date report was first received from source", elementNumber = "A.1.6b")
        String receivedate;

        @Element(name = "receivedateformat", required = false)
        @Convert(ReportInfoDateFormatConverter.class)
        String receivedateformat;

        @Element(name = "receiptdateformat", required = false)
        @Convert(ReportInfoDateFormatConverter.class)
        String receiptdateformat;

        @ElementList(entry = "primarysource", required = false, inline = true, type = PrimarySource.class)
        List<PrimarySource> primarysource;

        @Element(name = "receiptdate", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Date of receipt of the most recent information for\nthis report", elementNumber = "A.1.7b")
        String receiptdate;

        @Element(name = "companynumb", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Other Sender's Case Report Number", elementNumber = "A.1.10.2")
        String companynumb;

        @Element(name = "sender", required = false)
        Sender sender;

        @Element(name = "receiver", required = false)
        Receiver receiver;

        @Element(name = "patient", required = false)
        Patient patient;

        @Element(name = "additionaldocument", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Are additional documents available", elementNumber = "A.1.8.1")
        @Convert(YesNoConverter.class)
        String additionaldocument;

        @Element(name = "documentlist", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "List of Documents held by Sender", elementNumber = "A.1.8.2")
        String documentlist;

        @Element(name = "fulfillexpeditecriteria", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Does this case fulfill the local criteria for an\nexpedited report?", elementNumber = "A.1.9")
        @Convert(YesNoConverter.class)
        String fulfillexpeditecriteria;

        @Element(name = "duplicate", required = false)
        @Convert(YesNoConverter.class)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Other case identifiers in previous transmissions", elementNumber = "A.1.11")
        String duplicate;

        @Element(name = "medicallyconfirm", required = false)
        @Convert(YesNoConverter.class)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Was the case medically confirmed, if not initially\nfrom health professional?", elementNumber = "A.1.14")
        String medicallyconfirm;

        @ElementList(entry = "reportduplicate", required = false, inline = true, type = ReportDuplicate.class)
        List<ReportDuplicate> reportDuplicate;

        @Element(name = "attacheddocumentlist_extension", required = false)
        AttachedDocumentListExtension attachedDocumentListExtension;

        @Element(name = "casenullification", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Report nullification", elementNumber = "A.1.13")
        @Convert(YesNoConverter.class)
        String casenullification;

        @Element(name = "authoritynumb", required = false)
        String authoritynumb;

        @Element(name = "nullificationreason", required = false)
        @ElementInfo(section = ReportSection.SAFETY_REPORT_INFO, elementName = "Reason for Nullification", elementNumber = "A.1.13.1")
        String nullificationreason;
    }

    @Getter
    @Setter
    @ToString
    @Default(required = false, value = DefaultType.FIELD)
    public static class ReportDuplicate {
        @Element(name = "duplicatesource", required = false)
        @ElementInfo(section = ReportSection.DUPLICATE_REPORT_INFORMATION, elementName = "Source(s) of the Case Identifier", elementNumber = "A.1.11.1")
        String duplicatesource;

        @Element(name = "duplicatenumb", required = false)
        @ElementInfo(section = ReportSection.DUPLICATE_REPORT_INFORMATION, elementName = "Case identifiers", elementNumber = "A.1.11.2")
        String duplicatenumb;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class PrimarySource {

        @Element(name = "reportertitle", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter title", elementNumber = "A.2.1.1a")
        String reportertitle;

        @Element(name = "reportergivename", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter given name", elementNumber = "A.2.1.1b")
        String reportergivename;

        @Element(name = "reportermiddlename", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter Middle Name", elementNumber = "A.2.1.1c")
        String reportermiddlename;

        @Element(name = "reporterfamilyname", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter family name", elementNumber = "A.2.1.1d")
        String reporterfamilyname;

        @Element(name = "reporterorganization", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter organization", elementNumber = "A.2.1.2a")
        String reporterorganization;

        @Element(name = "reporterdepartment", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter Department", elementNumber = "A.2.1.2b")
        String reporterdepartment;

        @Element(name = "reporterstreet", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter street", elementNumber = "A.2.1.2c")
        String reporterstreet;

        @Element(name = "reportercity", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter City", elementNumber = "A.2.1.2d")
        String reportercity;

        @Element(name = "reporterstate", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter State or Province", elementNumber = "A.2.1.2e")
        String reporterstate;

        @Element(name = "reporterpostcode", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter postcode", elementNumber = "A.2.1.2f")
        String reporterpostcode;

        @Element(name = "reportercountry", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Reporter country", elementNumber = "A.2.1.3")
        @Convert(CountryConverter.class)
        String reportercountry;

        @Element(name = "qualification", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Qualification", elementNumber = "A.2.1.4")
        @Convert(QualificationConverter.class)
        String qualification;

        @Element(name = "studyname", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Study name", elementNumber = "A.2.3.1")
        String studyname;

        @Element(name = "sponsorstudynumb", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Sponsor Study Number", elementNumber = "A.2.3.2")
        String sponsorstudynumb;

        @Element(name = "observestudytype", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Study type in which the reaction(s)/event(s) were\nobserved", elementNumber = "A.2.3.3")
        @Convert(StudyTypeConverter.class)
        String observestudytype;

        @Element(name = "literaturereference", required = false)
        @ElementInfo(section = ReportSection.PRIMARY_SOURCE_INFO, elementName = "Literature reference(s)", elementNumber = "A.2.2")
        String literaturereference;

        @Element(name = "reporterphone_extension", required = false)
        String reporterphone_extension;

        @Element(name = "reporterfax_extension", required = false)
        String reporterfax_extension;

        @Element(name = "reporteremail_extension", required = false)
        String reporteremail_extension;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Sender {

        @Element(name = "sendertype", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Type", elementNumber = "A.3.1.1")
        @Convert(SenderTypeConverter.class)
        String sendertype;

        @Element(name = "senderorganization", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Sender Organization", elementNumber = "A.3.1.2")
        String senderorganization;

        @Element(name = "senderdepartment", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Sender Department", elementNumber = "A.3.1.3a")
        String senderdepartment;

        @Element(name = "sendertitle", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Title", elementNumber = "A.3.1.3b")
        String sendertitle;

        @Element(name = "sendergivename", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Given name", elementNumber = "A.3.1.3c")
        String sendergivename;

        @Element(name = "sendermiddlename", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Middle name", elementNumber = "A.3.1.3d")
        String sendermiddlename;

        @Element(name = "senderfamilyname", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Family name", elementNumber = "A.3.1.3e")
        String senderfamilyname;

        @Element(name = "senderstreetaddress", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Street address", elementNumber = "A.3.1.4a")
        String senderstreetaddress;

        @Element(name = "sendercity", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "City", elementNumber = "A.3.1.4b")
        String sendercity;

        @Element(name = "senderstate", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "State or Province", elementNumber = "A.3.1.4c")
        String senderstate;

        @Element(name = "senderpostcode", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Postcode", elementNumber = "A.3.1.4d")
        String senderpostcode;

        @Element(name = "sendercountrycode", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Country Code", elementNumber = "A.3.1.4e")
        String sendercountrycode;

        @Element(name = "sendertel", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Telephone", elementNumber = "A.3.1.4f")
        String sendertel;

        @Element(name = "sendertelextension", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Telephone extension", elementNumber = "A.3.1.4g")
        String sendertelextension;

        @Element(name = "sendertelcountrycode", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Telephone country code", elementNumber = "A.3.1.4h")
        String sendertelcountrycode;

        @Element(name = "senderfax", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Fax", elementNumber = "A.3.1.4i")
        String senderfax;

        @Element(name = "senderfaxextension", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Fax extension", elementNumber = "A.3.1.4j")
        String senderfaxextension;

        @Element(name = "senderfaxcountrycode", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "Fax country code", elementNumber = "A.3.1.4k")
        String senderfaxcountrycode;

        @Element(name = "senderemailaddress", required = false)
        @ElementInfo(section = ReportSection.SENDER_INFO, elementName = "E-mail address", elementNumber = "A.3.1.4l")
        String senderemailaddress;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Receiver {

        @Element(name = "receivertype", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Type", elementNumber = "A.3.2.1")
        @Convert(SenderTypeConverter.class)
        String receivertype;

        @Element(name = "receiverorganization", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Receiver Organization", elementNumber = "A.3.2.2a")
        String receiverorganization;

        @Element(name = "receiverdepartment", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Receiver Department", elementNumber = "A.3.2.2b")
        String receiverdepartment;

        @Element(name = "receivertitle", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Title", elementNumber = "A.3.2.2c")
        String receivertitle;

        @Element(name = "receivergivename", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Given name", elementNumber = "A.3.2.2d")
        String receivergivename;

        @Element(name = "receivermiddlename", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Middle name", elementNumber = "A.3.2.2e")
        String receivermiddlename;

        @Element(name = "receiverfamilyname", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Family name", elementNumber = "A.3.2.2f")
        String receiverfamilyname;

        @Element(name = "receiverstreetaddress", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Street address", elementNumber = "A.3.2.3a")
        String receiverstreetaddress;

        @Element(name = "receivercity", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "City", elementNumber = "A.3.2.3b")
        String receivercity;

        @Element(name = "receiverstate", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "State or Province", elementNumber = "A.3.2.3c")
        String receiverstate;

        @Element(name = "receiverpostcode", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Postcode", elementNumber = "A.3.2.3d")
        String receiverpostcode;

        @Element(name = "receivercountrycode", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Country Code", elementNumber = "A.3.2.3e")
        String receivercountrycode;

        @Element(name = "receivertel", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Telephone", elementNumber = "A.3.2.3f")
        String receivertel;

        @Element(name = "receivertelextension", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Telephone extension", elementNumber = "A.3.2.3g")
        String receivertelextension;

        @Element(name = "receivertelcountrycode", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Telephone country code", elementNumber = "A.3.2.3h")
        String receivertelcountrycode;

        @Element(name = "receiverfax", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Fax", elementNumber = "A.3.2.3i")
        String receiverfax;

        @Element(name = "receiverfaxextension", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Fax extension", elementNumber = "A.3.2.3j")
        String receiverfaxextension;

        @Element(name = "receiverfaxcountrycode", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "Fax country code", elementNumber = "A.3.2.3k")
        String receiverfaxcountrycode;

        @Element(name = "receiveremailaddress", required = false)
        @ElementInfo(section = ReportSection.RECEIVER_INFO, elementName = "E-mail address", elementNumber = "A.3.2.3l")
        String receiveremailaddress;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Patient {

        @Element(name = "patientinitial", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Patient", elementNumber = "B.1.1")
        String patientinitial;

        @Element(name = "patientgpmedicalrecordnumb", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "GP medical record number", elementNumber = "B.1.1.1a")
        String patientgpmedicalrecordnumb;

        @Element(name = "patientspecialistrecordnumb", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Specialist Record Number", elementNumber = "B.1.1.1b")
        String patientspecialistrecordnumb;

        @Element(name = "patienthospitalrecordnumb", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Hospital Record Number", elementNumber = "B.1.1.1c")
        String patienthospitalrecordnumb;

        @Element(name = "patientinvestigationnumb", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Investigation Number", elementNumber = "B.1.1.1d")
        String patientinvestigationnumb;

        @Element(name = "patientbirthdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String patientbirthdateformat;

        @Element(name = "patientbirthdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Date of birth", elementNumber = "B.1.2.1b")
        String patientbirthdate;

        @Element(name = "patientonsetage", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Age value", elementNumber = "B.1.2.2a")
        String patientonsetage;

        @Element(name = "patientonsetageunit", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Age unit", elementNumber = "B.1.2.2b")
        @Convert(AgeConverter.class)
        String patientonsetageunit;

        @Element(name = "gestationperiod", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Gestation period when reaction/event was\nobserved in the fetus", elementNumber = "B.1.2.2.1a")
        String gestationperiod;

        @Element(name = "gestationperiodunit", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Unit", elementNumber = "B.1.2.2.1b")
        @Convert(AgeConverter.class)
        String gestationperiodunit;

        @Element(name = "patientagegroup", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Patient Age Group", elementNumber = "B.1.2.3")
        @Convert(AgeGroupConverter.class)
        String patientagegroup;

        @Element(name = "patientweight", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Weight (kg)", elementNumber = "B.1.3")
        String patientweight;

        @Element(name = "patientheight", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Height (cm)", elementNumber = "B.1.4")
        String patientheight;

        @Element(name = "patientsex", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Sex", elementNumber = "B.1.5")
        @Convert(SexConverter.class)
        String patientsex;

        @Element(name = "lastmenstrualdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String lastmenstrualdateformat;

        @Element(name = "patientlastmenstrualdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Last menstrual period date", elementNumber = "B.1.6b")
        String lastmenstrualdate;

        @Element(name = "patientmedicalhistorytext", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Text for relevant medical history and concurrent\nconditions", elementNumber = "B.1.7.2")
        String patientmedicalhistorytext;

        @Element(name = "resultstestsprocedures", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Results of tests and procedures relevant to the\ninvestigation of the patient:", elementNumber = "B.3.2")
        String resultstestsprocedures;

        @ElementList(entry = "medicalhistoryepisode", required = false, inline = true, type = MedicalHistory.class)
        List<MedicalHistory> medicalhistoryepisode;

        @ElementList(entry = "patientpastdrugtherapy", required = false, inline = true, type = PastDrugTherapy.class)
        List<PastDrugTherapy> patientpastdrugtherapy;

        @Element(name = "patientdeath", required = false)
        PatientDeath patientDeath;

        @Element(name = "parent", required = false)
        Parent parent;

        @ElementList(entry = "reaction", required = false, inline = true, type = Reaction.class)
        List<Reaction> reaction;

        @ElementList(entry = "test", required = false, inline = true, type = LabTest.class)
        List<LabTest> test;

        @ElementList(entry = "drug", required = false, inline = true, type = Drug.class)
        List<Drug> drug;

        @Element(name = "summary", required = false)
        Summary summary;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class MedicalHistory {

        @Element(name = "patientepisodenamemeddraversion", required = false)
        @ElementInfo(section = ReportSection.MEDICAL_HISTORY, elementName = "MedDRA version for Medical History", elementNumber = "B.1.7.1a.1")
        @Convert(MedDraVersionConverter.class)
        String patientepisodenamemeddraversion;

        @Element(name = "patientepisodename", required = false)
        @ElementInfo(section = ReportSection.MEDICAL_HISTORY, elementName = "Disease / surgical procedure / etc.", elementNumber = "B.1.7.1a.2")
        @Convert(CauseReactionConverter.class)
        String patientepisodename;

        @Element(name = "patientmedicalstartdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String patientmedicalstartdateformat;

        @Element(name = "patientmedicalstartdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.MEDICAL_HISTORY, elementName = "Start Date", elementNumber = "B.1.7.1c")
        @Convert(DateFormatConverter.class)
        String patientmedicalstartdate;

        @Element(name = "patientmedicalcontinue", required = false)
        @ElementInfo(section = ReportSection.MEDICAL_HISTORY, elementName = "Continuing", elementNumber = "B.1.7.1d")
        @Convert(YesNoConverter.class)
        String patientmedicalcontinue;

        @Element(name = "patientmedicalenddateformat", required = false)
        @Convert(DateFormatConverter.class)
        String patientmedicalenddateformat;

        @Element(name = "patientmedicalenddate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.MEDICAL_HISTORY, elementName = "End Date", elementNumber = "B.1.7.1f")
        String patientmedicalenddate;

        @Element(name = "patientmedicalcomment", required = false)
        @ElementInfo(section = ReportSection.MEDICAL_HISTORY, elementName = "Comments", elementNumber = "B.1.7.1g")
        String patientmedicalcomment;

        @Element(name = "gestationperiod", required = false)
        String gestationperiod;

        @Element(name = "patientweight", required = false)
        String patientweight;

    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class PastDrugTherapy {

        @Element(name = "patientdrugname", required = false)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "Name of Drug as Reported", elementNumber = "B.1.8a")
        String patientdrugname;

        @Element(name = "patientdrugstartdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String patientdrugstartdateformat;

        @Element(name = "patientdrugstartdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "Start Date", elementNumber = "B.1.8c")
        String patientdrugstartdate;

        @Element(name = "patientdrugenddateformat", required = false)
        @Convert(DateFormatConverter.class)
        String patientdrugenddateformat;

        @Element(name = "patientdrugenddate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "End Date", elementNumber = "B.1.8e")
        String patientdrugenddate;

        @Element(name = "patientindicationmeddraversion", required = false)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "MedDRA version for indication", elementNumber = "B.1.8f.1")
        String patientindicationmeddraversion;

        @Element(name = "patientdrugindication", required = false)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "Indication", elementNumber = "B.1.8f.2")
        @Convert(CauseReactionConverter.class)
        String patientdrugindication;

        @Element(name = "patientdrgreactionmeddraversion", required = false)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "MedDRA version for reaction", elementNumber = "B.1.8g.1")
        String patientdrgreactionmeddraversion;

        @Element(name = "patientdrugreaction", required = false)
        @ElementInfo(section = ReportSection.DRUG_HISTORY, elementName = "Reaction", elementNumber = "B.1.8g.2")
        @Convert(CauseReactionConverter.class)
        String patientdrugreaction;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class PatientDeath {

        @Element(name = "patientdeathdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String patientdeathdateformat;

        @Element(name = "patientdeathdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Date of death", elementNumber = "B.1.9.1b")
        String patientdeathdate;

        @Element(name = "patientautopsyyesno", required = false)
        @ElementInfo(section = ReportSection.PATIENT_INFO, elementName = "Was autopsy done?", elementNumber = "B.1.9.3")
        @Convert(YesNoConverter.class)
        String patientautopsyyesno;

        @ElementList(entry = "patientdeathcause", required = false, inline = true, type = PatientDeathCause.class)
        List<PatientDeathCause> patientdeathcause;

        @ElementList(entry = "patientautopsy", required = false, inline = true, type = PatientAutopsy.class)
        List<PatientAutopsy> patientautopsy;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class PatientDeathCause {

        @Element(name = "patientdeathreportmeddraversion", required = false)
        @ElementInfo(section = ReportSection.IN_CASE_OF_DEATH, elementName = "MedDRA version for reported cause(s) of death", elementNumber = "B.1.9.2.a")
        @Convert(MedDraVersionConverter.class)
        String patientdeathreportmeddraversion;

        @Element(name = "patientdeathreport", required = false)
        @ElementInfo(section = ReportSection.IN_CASE_OF_DEATH, elementName = "Reported cause(s) of death", elementNumber = "B.1.9.2.b")
        @Convert(CauseReactionConverter.class)
        String patientdeathreport;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class PatientAutopsy {

        @Element(name = "patientdetermautopsmeddraversion", required = false)
        @ElementInfo(section = ReportSection.IN_CASE_OF_DEATH, elementName = "MedDRA Version for Autopsy Determined\nCause(s) of Death", elementNumber = "B.1.9.4a")
        @Convert(MedDraVersionConverter.class)
        String patientdetermautopsmeddraversion;

        @Element(name = "patientdetermineautopsy", required = false)
        @ElementInfo(section = ReportSection.IN_CASE_OF_DEATH, elementName = "Autopsy Determined Cause(s) of Death", elementNumber = "B.1.9.4b")
        @Convert(CauseReactionConverter.class)
        String patientdetermineautopsy;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Parent {

        @Element(name = "parentidentification", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Parent Initials", elementNumber = "B.1.10.1")
        String parentidentification;

        @Element(name = "parentbirthdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String parentbirthdateformat;

        @Element(name = "parentbirthdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Date of birth of parent", elementNumber = "B.1.10.2.1b")
        String parentbirthdate;

        @Element(name = "parentage", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Age Value", elementNumber = "B.1.10.2.2a")
        String parentage;

        @Element(name = "parentageunit", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Age unit", elementNumber = "B.1.10.2.2b")
        @Convert(AgeConverter.class)
        String parentageunit;

        @Element(name = "parentlastmenstrualdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String parentlastmenstrualdateformat;

        @Element(name = "parentlastmenstrualdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Last menstrual period date", elementNumber = "B.1.10.3b")
        String parentlastmenstrualdate;

        @Element(name = "parentweight", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Weight (kg) of parent", elementNumber = "B.1.10.4")
        String parentweight;

        @Element(name = "parentheight", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Height (cm) of parent", elementNumber = "B.1.10.5")
        String parentheight;

        @Element(name = "parentsex", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Sex of parent", elementNumber = "B.1.10.6")
        @Convert(SexConverter.class)
        String parentsex;

        @Element(name = "parentmedicalrelevanttext", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Text for relevant medical history and concurrent\nconditions of parent (not including reaction/event)", elementNumber = "B.1.10.7.2")
        String parentmedicalrelevanttext;

        @ElementList(entry = "parentmedicalhistoryepisode", required = false, inline = true, type = ParentMedicalHistory.class)
        List<ParentMedicalHistory> parentMedicalHistory;

        @ElementList(entry = "parentpastdrugtherapy", required = false, inline = true, type = ParentPastDrugTherapy.class)
        List<ParentPastDrugTherapy> parentpastdrugtherapy;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class ParentMedicalHistory {

        @Element(name = "parentmdepisodemeddraversion", required = false)
        @ElementInfo(section = ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT, elementName = "MedDRA Version for Parent Medical History", elementNumber = "B.1.10.7.1a.1")
        @Convert(MedDraVersionConverter.class)
        String parentmdepisodemeddraversion;

        @Element(name = "parentmedicalepisodename", required = false)
        @ElementInfo(section = ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT, elementName = "Disease / surgical procedure/ etc.", elementNumber = "B.1.10.7.1a.2")
        @Convert(ParamedicalEpisodeConverter.class)
        String parentmedicalepisodename;

        @Element(name = "parentmedicalstartdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String parentmedicalstartdateformat;

        @Element(name = "parentmedicalstartdate", required = false)
        @ElementInfo(section = ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT, elementName = "Start Date", elementNumber = "B.1.10.7.1c")
        String parentmedicalstartdate;

        @Element(name = "parentmedicalcontinue", required = false)
        @ElementInfo(section = ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT, elementName = "Continuing", elementNumber = "B.1.10.7.1d")
        @Convert(YesNoConverter.class)
        String parentmedicalcontinue;

        @Element(name = "parentmedicalenddateformat", required = false)
        @Convert(DateFormatConverter.class)
        String parentmedicalenddateformat;

        @Element(name = "parentmedicalenddate", required = false)
        @ElementInfo(section = ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT, elementName = "End Date", elementNumber = "B.1.10.7.1f")
        String parentmedicalenddate;

        @Element(name = "parentmedicalcomment", required = false)
        @ElementInfo(section = ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT, elementName = "Comments", elementNumber = "B.1.10.7.1g")
        String parentmedicalcomment;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class ParentPastDrugTherapy {

        @Element(name = "parentdrugname", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Name of drug as reported", elementNumber = "B.1.10.8a")
        String parentdrugname;

        @Element(name = "parentdrugstartdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String parentdrugstartdateformat;

        @Element(name = "parentdrugstartdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Start date", elementNumber = "B.1.10.8c")
        String parentdrugstartdate;

        @Element(name = "parentdrugenddateformat", required = false)
        @Convert(DateFormatConverter.class)
        String parentdrugenddateformat;

        @Element(name = "parentdrugenddate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "End date", elementNumber = "B.1.10.8e")
        String parentdrugenddate;

        @Element(name = "parentdrgindicationmeddraversion", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "MedDRA version for indication", elementNumber = "B.1.10.8f.1")
        String parentdrgindicationmeddraversion;

        @Element(name = "parentdrugindication", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Indication", elementNumber = "B.1.10.8f.2")
        @Convert(CauseReactionConverter.class)
        String parentdrugindication;

        @Element(name = "parentdrugreaction", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "Reactions (if any and known)", elementNumber = "B.1.10.8g.2")
        @Convert(CauseReactionConverter.class)
        String parentdrugreaction;

        @Element(name = "parentdrgreactionmeddraversion", required = false)
        @ElementInfo(section = ReportSection.PARENT_INFO, elementName = "MedDRA version for reaction/event term LLT", elementNumber = "B.2.i.1.a")
        String parentdrgreactionmeddraversion;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Reaction {

        @Element(name = "primarysourcereaction", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Reaction/event as reported by primary source", elementNumber = "B.2.i.0")
        String primarysourcereaction;

        @Element(name = "reactionmeddraversionllt", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "MedDRA version for reaction/event term LLT", elementNumber = "B.2.i.1.a")
        String reactionmeddraversionllt;

        @Element(name = "reactionmeddrallt", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Reaction/event in MedDRA terminology (LLT)", elementNumber = "B.2.i.1.b")
        @Convert(CauseReactionConverter.class)
        String reactionmeddrallt;

        @Element(name = "reactionmeddraversionpt", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "MedDRA version for reaction/event term PT", elementNumber = "B.2.i.2.a")
        String reactionmeddraversionpt;

        @Element(name = "reactionmeddrapt", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Reaction/event MedDRA term (PT)", elementNumber = "B.2.i.2.b")
        @Convert(CauseReactionConverter.class)
        String reactionmeddrapt;

        @Element(name = "termhighlighted", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Term highlighted by the reporter", elementNumber = "B.2.i.3")
        @Convert(TermHighlightedConverter.class)
        String termhighlighted;

        @Element(name = "reactionstartdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String reactionstartdateformat;

        @Element(name = "reactionstartdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Date of start of reaction/event", elementNumber = "B.2.i.4b")
        String reactionstartdate;

        @Element(name = "reactionenddateformat", required = false)
        @Convert(DateFormatConverter.class)
        String reactionenddateformat;

        @Element(name = "reactionenddate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Date of end of reaction/event", elementNumber = "B.2.i.5b")
        String reactionenddate;

        @Element(name = "reactionduration", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Duration of reaction/event", elementNumber = "B.2.i.6a")
        String reactionduration;

        @Element(name = "reactiondurationunit", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Duration unit", elementNumber = "B.2.i.6b")
        @Convert(TimeUnitConverter.class)
        String reactiondurationunit;

        @Element(name = "reactionoutcome", required = false)
        @ElementInfo(section = ReportSection.REACTION_INFO, elementName = "Outcome of reaction/event at the time of last\n observation", elementNumber = "B.2.i.8")
        @Convert(OutcomeConverter.class)
        String reactionoutcome;

        @Element(name = "reactionfirsttime", required = false)
        String reactionfirsttime;

        @Element(name = "reactionfirsttimeunit", required = false)
        String reactionfirsttimeunit;

        @Element(name = "reactionlasttime", required = false)
        String reactionlasttime;

        @Element(name = "reactionlasttimeunit", required = false)
        String reactionlasttimeunit;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class LabTest {

        @Element(name = "testdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String testdateformat;

        @Element(name = "testdate", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Date", elementNumber = "B.3.1b")
        String testdate;

        @Element(name = "testname", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Test", elementNumber = "B.3.1c")
        String testname;

        @Element(name = "testresult", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Result", elementNumber = "B.3.1d")
        String testresult;

        @Element(name = "testunit", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Unit", elementNumber = "B.3.1e")
        String testunit;

        @Element(name = "lowtestrange", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Normal low range", elementNumber = "B.3.1.1")
        String lowtestrange;

        @Element(name = "hightestrange", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "Normal high range", elementNumber = "B.3.1.2")
        String hightestrange;

        @Element(name = "moreinformation", required = false)
        @ElementInfo(section = ReportSection.LAB_TEST_INFO, elementName = "More information available (Y/N)", elementNumber = "B.3.1.3")
        @Convert(YesNoConverter.class)
        String moreinformation;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Drug {

        @Element(name = "drugcharacterization", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Characterization of drug role", elementNumber = "B.4.k.1")
        @Convert(DrugRoleConverter.class)
        String drugcharacterization;

        @Element(name = "obtaindrugcountry", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Identification of the country where the drug was\nobtained", elementNumber = "B.4.k.2.3")
        @Convert(CountryConverter.class)
        String obtaindrugcountry;

        @Element(name = "drugauthorizationcountry", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Country of authorization/application", elementNumber = "B.4.k.4.2")
        @Convert(CountryConverter.class)
        String drugauthorizationcountry;

        @Element(name = "drugauthorizationholder", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Name of holder/applicant", elementNumber = "B.4.k.4.3")
        String drugauthorizationholder;

        @Element(name = "drugcumulativedosagenumb", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "cumulative dose to first reaction (number)", elementNumber = "B.4.k.5.6")
        String drugcumulativedosagenumb;

        @Element(name = "drugcumulativedosageunit", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "cumulative dose to first reaction (unit)", elementNumber = "B.4.k.5.7")
        @Convert(DoseUnitConverter.class)
        String drugcumulativedosageunit;

        @Element(name = "drugdosagetext", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Dosage text", elementNumber = "B.4.k.6")
        String drugdosagetext;

        @Element(name = "drugadministrationroute", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Route of administration", elementNumber = "B.4.k.8")
        @Convert(DrugAdministrationRouteConverter.class)
        String drugadministrationroute;

        @Element(name = "drugparadministration", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Parent route of administration (in case of a parent\nchild/fetus report)", elementNumber = "B.4.k.9")
        @Convert(DrugAdministrationRouteConverter.class)
        String drugparadministration;

        @Element(name = "reactiongestationperiod", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Gestation period at time of exposure", elementNumber = "B.4.k.10a")
        String reactiongestationperiod;

        @Element(name = "reactiongestationperiodunit", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Gestation period unit", elementNumber = "B.4.k.10b")
        @Convert(AgeConverter.class)
        String reactiongestationperiodunit;

        @Element(name = "drugindicationmeddraversion", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "MedDRA version for indication", elementNumber = "B.4.k.11a")
        String drugindicationmeddraversion;

        @Element(name = "drugindication", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Indication for use in the case", elementNumber = "B.4.k.11b")
        @Convert(IndicationOfUseConverter.class)
        String drugindication;

        @Element(name = "drugstartdateformat", required = false)
        @Convert(DateFormatConverter.class)
        String drugstartdateformat;

        @Element(name = "drugstartdate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Date of start of drug", elementNumber = "B.4.k.12b")
        String drugstartdate;

        @Element(name = "drugstartperiod", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Time interval between beginning of drug\nadministration and start of reaction/event", elementNumber = "B.4.k.13.1a")
        String drugstartperiod;

        @Element(name = "drugstartperiodunit", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Time unit", elementNumber = "B.4.k.13.1b")
        @Convert(TimeUnitConverter.class)
        String drugstartperiodunit;

        @Element(name = "druglastperiod", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Time interval between last dose of drug and start of\nreaction/event", elementNumber = "B.4.k.13.2a")
        String druglastperiod;

        @Element(name = "druglastperiodunit", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Time unit", elementNumber = "B.4.k.13.2b")
        @Convert(TimeUnitConverter.class)
        String druglastperiodunit;

        @Element(name = "drugenddateformat", required = false)
        @Convert(DateFormatConverter.class)
        String drugenddateformat;

        @Element(name = "drugenddate", required = false, type = Date.class)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Date of last administration", elementNumber = "B.4.k.14b")
        String drugenddate;

        @Element(name = "drugtreatmentduration", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Duration of drug administration", elementNumber = "B.4.k.15a")
        String drugtreatmentduration;

        @Element(name = "drugtreatmentdurationunit", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Time unit", elementNumber = "B.4.k.15b")
        @Convert(TimeUnitConverter.class)
        String drugtreatmentdurationunit;

        @Element(name = "actiondrug", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Action(s) taken with drug", elementNumber = "B.4.k.16")
        @Convert(DrugActionConverter.class)
        String actiondrug;

        @Element(name = "drugrecurreadministration", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Did reaction recur on readministration?", elementNumber = "B.4.k.17.1")
        @Convert(YesNoConverter.class)
        String drugrecurreadministration;

        @Element(name = "medicinalproduct", required = false)
        String medicinalproduct;

        @Element(name = "drugstructuredosagenumb", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "dose (number)", elementNumber = "B.4.k.5.1")
        String drugstructuredosagenumb;

        @Element(name = "drugstructuredosageunit", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "dose (unit)", elementNumber = "B.4.k.5.2")
        @Convert(DoseUnitConverter.class)
        String drugstructuredosageunit;

        @Element(name = "drugseparatedosagenumb", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "number of separate dosages", elementNumber = "B.4.k.5.3")
        String drugseparatedosagenumb;

        @Element(name = "drugintervaldosageunitnumb", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "number of units in the interval", elementNumber = "B.4.k.5.4")
        String drugintervaldosageunitnumb;

        @Element(name = "drugintervaldosagedefinition", required = false, type = Frequency.class)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "definition of the interval", elementNumber = "B.4.k.5.5")
        String drugintervaldosagedefinition;

        @ElementList(entry = "activesubstance", required = false, type = ActiveSubstance.class, inline = true)
        List<ActiveSubstance> activeSubstances;

        @ElementList(entry = "drugrecurrence", required = false, type = DrugRecurrence.class, inline = true)
        List<DrugRecurrence> drugrecurrence;

        @ElementList(entry = "drugreactionrelatedness", required = false, inline = true, type = DrugReactionRelatedness.class)
        List<DrugReactionRelatedness> drugreactionrelatedness;

        @Element(name = "drugbatchnumb", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Batch/lot number", elementNumber = "B.4.k.3")
        String drugbatchnumb;

        @Element(name = "drugdosageform", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Pharmaceutical form (Dosage form)", elementNumber = "B.4.k.7")
        String drugdosageform;

        @Element(name = "drugadditional", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Additional information on drug", elementNumber = "B.4.k.19")
        String drugadditional;

        @Element(name = "drugauthorizationnumb", required = false)
        @ElementInfo(section = ReportSection.DRUG_INFO, elementName = "Authorization/Application Number", elementNumber = "B.4.k.4.1")
        String drugauthorizationnumb;

        @Setter
        @Getter
        @Default(required = false, value = DefaultType.FIELD)
        @ToString
        public static class ActiveSubstance {

            @Element(name = "activesubstancename", required = false)
            @ElementInfo(section = ReportSection.ACTIVE_SUBSTANCE, elementName = "Active Drug substance names", elementNumber = "B.4.k.2.2")
            String activesubstancename;

        }

        @Setter
        @Getter
        @Default(required = false, value = DefaultType.FIELD)
        @ToString
        public static class DrugReactionRelatedness {

            @Element(name = "drugreactionassesmeddraversion", required = false)
            @ElementInfo(section = ReportSection.RELATEDNESS_OF_DRUG_REACTION, elementName = "MedDRA version for Reaction assessed", elementNumber = "B.4.k.18.1a")
            @Convert(MedDraVersionConverter.class)
            String drugreactionassesmeddraversion;

            @Element(name = "drugreactionasses", required = false)
            @ElementInfo(section = ReportSection.RELATEDNESS_OF_DRUG_REACTION, elementName = "Reaction assessed", elementNumber = "B.4.k.18.1b")
            String drugreactionasses;

            @Element(name = "drugassessmentsource", required = false)
            @ElementInfo(section = ReportSection.RELATEDNESS_OF_DRUG_REACTION, elementName = "Source of assessment", elementNumber = "B.4.k.18.2")
            String drugassessmentsource;

            @Element(name = "drugassessmentmethod", required = false)
            @ElementInfo(section = ReportSection.RELATEDNESS_OF_DRUG_REACTION, elementName = "Method of assessment", elementNumber = "B.4.k.18.3")
            String drugassessmentmethod;

            @Element(name = "drugresult", required = false)
            @ElementInfo(section = ReportSection.RELATEDNESS_OF_DRUG_REACTION, elementName = "Result", elementNumber = "B.4.k.18.4")
            String drugresult;
        }
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class Summary {

        @Element(name = "narrativeincludeclinical", required = false)
        @ElementInfo(section = ReportSection.SUMMARY, elementName = "Case narrative", elementNumber = "B.5.1")
        String narrativeincludeclinical;

        @Element(name = "reportercomment", required = false)
        @ElementInfo(section = ReportSection.SUMMARY, elementName = "Reporter's comments", elementNumber = "B.5.2")
        String reportercomment;

        @Element(name = "senderdiagnosismeddraversion", required = false)
        @ElementInfo(section = ReportSection.SUMMARY, elementName = "MedDRA Version for Sender’s diagnosis", elementNumber = "B.5.3a")
        String senderdiagnosismeddraversion;

        @Element(name = "senderdiagnosis", required = false)
        @ElementInfo(section = ReportSection.SUMMARY, elementName = "Sender's diagnosis/syndrome and/or reclassification", elementNumber = "B.5.3b")
        String senderdiagnosis;

        @Element(name = "sendercomment", required = false)
        @ElementInfo(section = ReportSection.SUMMARY, elementName = "Sender's comments", elementNumber = "B.5.4")
        String sendercomment;

        @Element(name = "attachments_extension", required = false)
        String attachments_extension;

        @Element(name = "overflow_extension", required = false)
        String overflow_extension;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class LinkedReport {
        @Element(name = "linkreportnumb", required = false)
        String linkreportnumb;
    }

    @Setter
    @Getter
    @Default(required = false, value = DefaultType.FIELD)
    @ToString
    public static class DrugRecurrence {
        @Element(name = "drugrecuraction", required = false)
        String drugrecuraction;

        @Element(name = "drugrecuractionmeddraversion", required = false)
        String drugrecuractionmeddraversion;
    }
}