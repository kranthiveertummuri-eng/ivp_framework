package utils;

import data.enums.caseintake.StorageFileName;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.*;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import static data.SystemProperties.*;
import static data.enums.caseintake.StorageFileName.*;
import static helpers.EnvironmentHelper.ENV;

public class E2bFormUtil {

    private static final String E2B_R2_ID_TAG = "messagenumb",
            SENDER_IDENTIFIER = "messagesenderidentifier",
            RECEIVER_IDENTIFIER = "messagereceiveridentifier",
            SENDER_ORGANIZATION = "senderorganization",
            RECEIVER_ORGANIZATION = "receiverorganization",
            E2B_R3_ID_TAG = "id",
            E2B_R3_ID_ATTRIBUTE = "extension",
            SAFETY_REPORT_ID= "safetyreportid",
            COMPANYNUMB = "companynumb",
            DUPLICATE_NUMBER = "duplicatenumb",
            STUDY_ID = "sponsorstudynumb",
            PATIENT_INVESTIGATION_NUMB = "patientinvestigationnumb",
            PATIENT_GP_MEDICAL_RECORD_NUMB = "patientgpmedicalrecordnumb",
            REPORTER_FIRST_NAME = "reportergivename",
            REPORTER_LAST_NAME = "reporterfamilyname",
            PATIENT_INITIALS = "patientinitial";
    private static final int R3_ID_TAG_NUMBER = 0,
            R3_SENDER_IDENTIFIER_TAG_NUMBER = 3,
            R3_RECEIVER_IDENTIFIER_TAG_NUMBER = 2,
            R3_SENDER_ORGANIZATION_TAG_NUMBER = 23,
            R3_RECEIVER_ORGANIZATION_TAG_NUMBER = 22,
            R3_EMA_SENDER_ORGANIZATION_TAG_NUMBER = 23,
            R3_EMA_RECEIVER_ORGANIZATION_TAG_NUMBER = 22;

    private static final String SENDER_IDENTIFIER_XPATH = "//sender/device/id";
    private static final String RECEIVER_IDENTIFIER_XPATH = "//receiver/device/id";
    private static final String KIND_OF_PRODUCT_BY_INDEX_XPATH = "//PORR_IN049016UV[%s]//kindOfProduct//name";
    private static final String KIND_OF_PRODUCTS_XPATH = "//PORR_IN049016UV//kindOfProduct//name";
    private static final String INVESTIGATION_EVENT_XPATH = "//PORR_IN049016UV//investigationEvent/id";
    private static final String RESEARCH_STUDY_XPATH = "//PORR_IN049016UV//researchStudy/id";
    private static final String EMDR_SENDER_ID_XPATH = "//PORR_IN040001UV01//sender//device//asAgent//name";
    private static final String EMDR_RECEIVER_ID_XPATH = "//PORR_IN040001UV01//receiver//device//asAgent//name";

    public static File getUniqueE2bR2Form() {
        Document document = getXmlDocument(E2B_R2);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2Sender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2Receiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2Sender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2FormWithSpecialCharacters(String specialCharacters) {
        Document document = getXmlDocument(E2B_R2);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, specialCharacters+RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2Sender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2Receiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2Sender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2Form(StorageFileName file) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2Sender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2Receiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2Sender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2Form(StorageFileName file, String sender, String receiver) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, sender);
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, receiver);
        modifyXmlTagContent(document, SENDER_ORGANIZATION, sender);
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, receiver);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2PlusForm() {
        Document document = getXmlDocument(E2B_R2_PLUS);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2PlusSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2PlusReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2PlusSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2PlusReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2PlusForm(StorageFileName file) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2PlusSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2PlusReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2PlusSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2PlusReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bEmaForm() {
        Document document = getXmlDocument(E2B_EMA);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getEmaSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getEmaReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getEmaSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getEmaReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3EmaForm(StorageFileName file) {
        Document document = getXmlDocument(file);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3Sender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3Receiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3Sender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3EmaForm() {
        Document document = getXmlDocument(StorageFileName.E2B_R3);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3Sender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3Receiver());
        modifyR3Extension(document, R3_EMA_SENDER_ORGANIZATION_TAG_NUMBER, ENV.getR3Sender());
        modifyR3Extension(document, R3_EMA_RECEIVER_ORGANIZATION_TAG_NUMBER, ENV.getR3Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2EmaForm(StorageFileName file) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getEmaSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getEmaReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getEmaSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getEmaReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2EmaForm() {
        Document document = getXmlDocument(E2B_R2_EMA);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getEmaSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getEmaReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getEmaSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getEmaReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviForm() {
        Document document = getXmlDocument(E2B_PVI);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        return getModifiedXmlFile(document);
    }
    public static File getUniqueE2bPviAutoCaseForm(StorageFileName file) {
        String reportID= RandomUtil.getRandomString(5);
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagContent(document, SAFETY_REPORT_ID, "PVI-GB-2020-"+reportID);
        modifyXmlTagContent(document, COMPANYNUMB, "PVI-GB-2020-"+reportID);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviAutoCaseFormWithUniqueStudyIdAndPatientId(StorageFileName file, String studyId, String patientId) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagContent(document, STUDY_ID, studyId);
        modifyXmlTagContent(document, PATIENT_INVESTIGATION_NUMB, patientId);
        modifyXmlTagContent(document, PATIENT_GP_MEDICAL_RECORD_NUMB, patientId);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviAutoCaseFormWithUniqueReporter(StorageFileName file, String reporterFirstName, String reporterLastName) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagContent(document, REPORTER_FIRST_NAME, reporterFirstName);
        modifyXmlTagContent(document, REPORTER_LAST_NAME, reporterLastName);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviAutoCaseFormWithUniquePatientInitials(StorageFileName file, String patientInitials) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagContent(document, PATIENT_INITIALS, patientInitials);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviAutoCaseForm(StorageFileName file, String safetyReportId) {
        String reportID = RandomUtil.getRandomString(5);
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagContent(document, SAFETY_REPORT_ID, safetyReportId);
        modifyXmlTagContent(document, COMPANYNUMB, "PVI-GB-2020-" + reportID);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviWithDuplicateNumberAutoCaseForm(StorageFileName file) {
        String reportID = RandomUtil.getRandomString(5);
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagContent(document, SAFETY_REPORT_ID, "PVI-GB-2020-" + reportID);
        modifyXmlTagContent(document, COMPANYNUMB, "PVI-GB-2020-" + reportID);
        modifyXmlTagContent(document, DUPLICATE_NUMBER, "PVI-GB-2020-" + reportID);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviAutoCaseForm(StorageFileName file, List<String> reportID) {
        Document document = getXmlDocument(file);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        modifyXmlTagsContent(document, SAFETY_REPORT_ID, reportID);
        modifyXmlTagsContent(document, COMPANYNUMB, reportID);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviForm(StorageFileName fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bFormWithUpdatedMessageNumb(String fileName) {
        Document document = getXmlDocumentFromTarget(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3Form() {
        Document document = getXmlDocument(StorageFileName.E2B_R3);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3Sender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3Receiver());
        modifyR3Extension(document, R3_SENDER_ORGANIZATION_TAG_NUMBER, ENV.getR3Sender());
        modifyR3Extension(document, R3_RECEIVER_ORGANIZATION_TAG_NUMBER, ENV.getR3Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3Form(String e2bR3FileName) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3Sender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3Receiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3Sender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3Receiver());
        return getModifiedXmlFile(document);
    }

    public static File getE2bR3Form(String e2bR3FileName) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        return getModifiedXmlFile(document);
    }

    public static File getE2bR3FormWithUniqueInvestigationEventAndResearchStudy(String e2bR3FileName, String investigationEvent, String researchStudy) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3xmlTagsAttribute(document, INVESTIGATION_EVENT_XPATH, E2B_R3_ID_ATTRIBUTE, investigationEvent);
        modifyR3xmlTagsAttribute(document, RESEARCH_STUDY_XPATH, E2B_R3_ID_ATTRIBUTE, researchStudy);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3PMDAForm(String e2bR3FileName) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3_pmda_sender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3_pmda_receiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3_pmda_sender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3_pmda_receiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3FormWithUniqueProduct(int indexOfICSR, String e2bR3FileName) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageReceiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageReceiver());
        modifyR3xmlTagContent(document, String.format(KIND_OF_PRODUCT_BY_INDEX_XPATH, indexOfICSR), "DRUG-" + System.currentTimeMillis());
        return getModifiedXmlFile(document);
    }
    public static File getUniqueE2bR3EUTriageFormWithUniqueProduct(int indexOfICSR, String e2bR3FileName) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageReceiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageReceiver());
        modifyR3xmlTagContent(document, String.format(KIND_OF_PRODUCT_BY_INDEX_XPATH, indexOfICSR), "DRUG-" + System.currentTimeMillis());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3FormWithUniqueProducts(String e2bR3FileName) {
        Document document = getXmlDocument(e2bR3FileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageReceiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageReceiver());
        modifyR3xmlTagsContentWithRandomValues(document, KIND_OF_PRODUCTS_XPATH);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2NewForm() {
        return getUniqueE2bR2NewForm(E2B_R2);
    }

    public static File getUniqueE2bR2NewForm(StorageFileName storageFileName) {
        Document document = getXmlDocument(storageFileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2FDANewSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2FDANewReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2FDANewSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2FDANewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2FormWithReceiver2(StorageFileName storageFileName) {
        Document document = getXmlDocument(storageFileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2FDANewSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2FDANewReceiver2());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2FDANewSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2FDANewReceiver2());       return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2PlusNewForm() {
        return getUniqueE2bR2PlusNewForm(E2B_R2_PLUS_EU);
    }

    public static File getUniqueE2bR2PlusNewForm(StorageFileName storageFileName) {
        Document document = getXmlDocument(storageFileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2PlusNewSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2PlusNewReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2PlusNewSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2PlusNewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bEmaNewForm() {
        Document document = getXmlDocument(E2B_EMA);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2EmaNewSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2EmaNewReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2EmaNewSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2EmaNewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bCollectForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getCollectSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getCollectReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getCollectSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getCollectReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bPviNewForm() {
        return getUniqueE2bPviNewForm(E2B_PVI_EU);
    }

    public static File getUniqueE2bPviNewForm(StorageFileName storageFileName) {
        Document document = getXmlDocument(storageFileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getPviNewSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getPviNewReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getPviNewSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getPviNewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR2EmaNewForm(StorageFileName fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getR2EmaNewSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getR2EmaNewReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getR2EmaNewSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getR2EmaNewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3NewForm(StorageFileName storageFileName) {
        Document document = getXmlDocument(storageFileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3EMANewSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3EMANewReceiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3EMANewSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3EMANewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3NewForm(StorageFileName storageFileName, String sender, String receiver) {
        Document document = getXmlDocument(storageFileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, sender);
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, receiver);
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, sender);
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, receiver);
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3FormWithReceiver2(StorageFileName storageFileName) {
        Document document = getXmlDocument(storageFileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3EMANewSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3EMANewReceiver2());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3EMANewSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3EMANewReceiver2());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bR3WithSpecialCharacters(String specialCharacters) {
        Document document = getXmlDocument(StorageFileName.E2B_R3);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, specialCharacters+RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getR3EMANewSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getR3EMANewReceiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3EMANewSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getR3EMANewReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bHaSwissMedicForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getHaSwissMedicSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getHaSwissMedicReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getHaSwissMedicSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getHaSwissMedicReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bBpCanadaForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getBpCanadaSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getBpCanadaReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getBpCanadaSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getBpCanadaReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueE2bBpMHRAForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        modifyXmlTagContent(document, SENDER_IDENTIFIER, ENV.getBpMhraSender());
        modifyXmlTagContent(document, RECEIVER_IDENTIFIER, ENV.getBpMhraReceiver());
        modifyXmlTagContent(document, SENDER_ORGANIZATION, ENV.getBpMhraSender());
        modifyXmlTagContent(document, RECEIVER_ORGANIZATION, ENV.getBpMhraReceiver());
        return getModifiedXmlFile(document);
    }
    public static File getUniqueE2bEuTriageForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3Extension(document, R3_SENDER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageSender());
        modifyR3Extension(document, R3_RECEIVER_IDENTIFIER_TAG_NUMBER, ENV.getEuTriageReceiver());
        modifyR3xmlTagsAttribute(document, SENDER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageSender());
        modifyR3xmlTagsAttribute(document, RECEIVER_IDENTIFIER_XPATH, E2B_R3_ID_ATTRIBUTE, ENV.getEuTriageReceiver());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueEMDRForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyR3Extension(document, R3_ID_TAG_NUMBER, RandomUtil.getRandomString());
        modifyR3xmlTagContent(document, EMDR_SENDER_ID_XPATH, ENV.getEmdrSender());
        modifyR3xmlTagContent(document, EMDR_RECEIVER_ID_XPATH, ENV.getEmdrReceiver());
        return getModifiedXmlFile(document);
    }
    public static File getUniqueEmailE2bForm() {
        Document document = getXmlDocument("Email_e2b.xml");
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        return getModifiedXmlFile(document);
    }

    public static File getUniqueEmailE2bForm(String fileName) {
        Document document = getXmlDocument(fileName);
        modifyXmlTagContent(document, E2B_R2_ID_TAG, RandomUtil.getRandomString());
        return getModifiedXmlFile(document);
    }

    private static Document getXmlDocument(StorageFileName storageFileName) {
        Document document = null;
        try {
            document = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(FileUtil.getE2BFileByName(storageFileName));
        } catch (SAXException | IOException | ParserConfigurationException pce) {
            pce.printStackTrace();
        }
        return document;
    }

    private static Document getXmlDocument(String fileName) {
        Document document = null;
        try {
            document = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(new File(Thread.currentThread().getContextClassLoader().getResource(E2B_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER + fileName).toURI()));
        } catch (SAXException | IOException | ParserConfigurationException pce) {
            pce.printStackTrace();
        } catch (URISyntaxException | NullPointerException e) {
            throw new RuntimeException("File " + fileName + " not found.");
        }
        return document;
    }

    private static Document getXmlDocumentFromTarget(String fileName) {
        Document document = null;
        String xmlFilePath = TARGET_FOLDER_PATH + FILE_SEPERATOR + fileName;

        try {
            document = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(new File(xmlFilePath));
        } catch (SAXException | IOException | ParserConfigurationException pce) {
            pce.printStackTrace();
        } catch (NullPointerException e) {
            throw new RuntimeException("File " + fileName + " not found.");
        }
        return document;
    }

    private static File getModifiedXmlFile(Document document) {
        DOMSource source = new DOMSource(document);
        File file = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        StreamResult result = new StreamResult(file);
        try {
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            transformer.transform(source, result);
        } catch (TransformerException e) {
            e.printStackTrace();
        }
        return file;
    }

    private static void modifyXmlTagContent(Document document, String tag, String value) {
        document.getElementsByTagName(tag)
                .item(0)
                .setTextContent(value);
    }

    private static void modifyXmlTagsContent(Document document, String tag, List<String> values) {
        NodeList nodes = document.getElementsByTagName(tag);
        for (int i=0; i<nodes.getLength(); i++){
            nodes.item(i).setTextContent(values.get(i));
        }
    }

    private static void modifyR3Extension(Document document, int tagNumber, String value) {
        document.getElementsByTagName(E2B_R3_ID_TAG)
                .item(tagNumber)
                .getAttributes()
                .getNamedItem(E2B_R3_ID_ATTRIBUTE)
                .setTextContent(value);
    }

    private static void modifyR3xmlTagsAttribute(Document document, String xpathToTagElements, String attribute, String value) {
        XPath xPath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xPath.evaluate(xpathToTagElements, document, XPathConstants.NODESET);
            int size = nodes.getLength();
            for (int i = 0; i < size; i++) {
                Node node = nodes.item(i);
                node.getAttributes().getNamedItem(attribute).setTextContent(value);
            }
        } catch (XPathExpressionException e) {
            throw new RuntimeException(e);
        }
    }

    private static void modifyR3xmlTagContent(Document document, String xpathToTagElements, String value) {
        XPath xPath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xPath.evaluate(xpathToTagElements, document, XPathConstants.NODESET);
            int size = nodes.getLength();
            for (int i = 0; i < size; i++) {
                Node node = nodes.item(i);
                node.setTextContent(value);
            }
        } catch (XPathExpressionException e) {
            throw new RuntimeException(e);
        }
    }

    private static void modifyR3xmlTagsContentWithRandomValues(Document document, String xpathToTagElements) {
        XPath xPath = XPathFactory.newInstance().newXPath();
        try {
            NodeList nodes = (NodeList) xPath.evaluate(xpathToTagElements, document, XPathConstants.NODESET);
            int size = nodes.getLength();
            for (int i = 0; i < size; i++) {
                Node node = nodes.item(i);
                node.setTextContent(RandomUtil.getRandomString(15));
            }
        } catch (XPathExpressionException e) {
            throw new RuntimeException(e);
        }
    }

    public static File modifyXMLFileByXpath(String file, String xpath, String data){
        Document document = getXmlDocument(file);

        XPath xpathObj = XPathFactory.newInstance().newXPath();
        try {
            XPathExpression expr = xpathObj.compile(xpath);
            Object result = expr.evaluate(document, XPathConstants.NODESET);
            NodeList nodes = (NodeList) result;

            if (!(nodes.getLength() == 0)) {
                nodes.item(0).setTextContent(data);
            }

        } catch (XPathExpressionException e) {

        }
        return getModifiedXmlFile(document);
    }

    public static List<String> getXMLTagValue(Document document, String xpath){
        List<String> tagValueList=new ArrayList<>();

        XPath xpathObj = XPathFactory.newInstance().newXPath();
        try {
            XPathExpression expr = xpathObj.compile(xpath);
            Object result = expr.evaluate(document, XPathConstants.NODESET);
            NodeList nodes = (NodeList) result;

            if (!(nodes.getLength() == 0)) {
                for (int i=0; i<nodes.getLength(); i++){
                    tagValueList.add(nodes.item(i).getTextContent());
                }
                //tagValue=nodes.item(0).getTextContent();
            }

        } catch (XPathExpressionException e) {

        }
        return tagValueList;
    }

    public static String getXMLTagExtensionValue(String file, String xpath){
        Document document = getXmlDocument(file);
        String tagValue = "";

        XPath xpathObj = XPathFactory.newInstance().newXPath();
        try {
            XPathExpression expr = xpathObj.compile(xpath);
            Object result = expr.evaluate(document, XPathConstants.NODESET);
            NodeList nodes = (NodeList) result;

            if (!(nodes.getLength() == 0)) {
                for (int i=0; i<nodes.getLength(); i++){
                    tagValue = nodes.item(i).getAttributes().getNamedItem("extension").getNodeValue();
                }
                //tagValue=nodes.item(0).getTextContent();
            }

        } catch (XPathExpressionException e) {

        }
        return tagValue;
    }

}
