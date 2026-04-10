package repository.reportrepo;

import com.github.javafaker.Faker;
import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.CaseModelBuilder;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseSubmission.builders.VersionModelBuilder;
import data.models.sfobjects.RecordModel;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static data.enums.casesubmission.AcknowledgmentStatus.*;
import static java.util.Objects.isNull;
import static org.assertj.core.api.Assertions.fail;


public interface IDataHelper {

    Faker faker = new Faker();
    ITemplateCommonReportRepo repository = CommonReportRepository.getReportRepository();

    default RecordModel getRandomRecordModel(List<RecordModel> recordModels) {
        if (recordModels.size() == 1) {
            return recordModels.get(0);
        }
        return recordModels.get(faker.number().numberBetween(0, recordModels.size() - 1));
    }

    default RecordModel getRandomRecordModelNew(List<RecordModel> recordModels) {
        if (recordModels.size() == 1) {
            return recordModels.get(0);
        }
        return recordModels.get(faker.number().numberBetween(recordModels.size()/2, recordModels.size() - 1));
    }

    default List<RecordModel> getRandomRecordsModelFromList(List<RecordModel> list, int totalItems) {
        List<RecordModel> newList = new ArrayList<>();
        for (int i = 0; i < totalItems; i++) {
            int randomIndex = faker.number().numberBetween(0, list.size());
            newList.add(list.get(randomIndex));
            list.remove(randomIndex);
        }
        return newList;
    }

    default List<String> getRandomElementsFromList(List<String> list, int totalItems) {
        List<String> newList = new ArrayList<>();
        if (list.size() < totalItems) {
            fail("There is not enough data: expected: >= " + totalItems + " records: actually exist: " + list.size());
        }
        for (int i = 0; i < totalItems; i++) {
            int randomIndex = faker.number().numberBetween(0, list.size());
            newList.add(list.get(randomIndex));
            list.remove(randomIndex);
        }
        return newList;
    }

    default List<String> getOneReportValue(List<RecordModel> recordModels, Function<RecordModel, String> record) {
        return getRandomElementsFromList(recordModels.stream().map(record).distinct().collect(Collectors.toList()), 1);
    }

    default List<String> getReportValues(List<RecordModel> recordModels, Function<RecordModel, String> record) {
        return getRandomElementsFromList(recordModels.stream().map(record).distinct().collect(Collectors.toList()), 2);
    }

    default ReportModel buildDocumentModel(RecordModel report) {
        return new ReportModelBuilder().documentDateAdded(getDate(report.getDocumentDateAdded()))
                .documentName(report.getReportName())
                .caseId(report.getCsrReport().getCsrCase().getCaseId())
                .documentName(report.getDocumentFileName())
                .destination(report.getCsrReport().getDestination_R().getReportDestinationName())
                .reportForm(report.getCsrReport().getReportForm_R().getReportFormName())
                .build();
    }

    default ReportModel buildReportModel(RecordModel report) {
       ReportModelBuilder reportModelBuilder = new ReportModelBuilder().reportName(report.getReportName())
                .caseId(report.getCaseId())
                .id(0)
                .reportId(report.getId())
                .license(report.getLicenseName())
                .licenseType(report.getReportLicenseCode() == null ? null : report.getReportLicenseCode().getLicenseCodeType())
                .reportForm(getReportFormNameByFormId(report.getReportFormId()))

                .destination(getReportDestinationByDestinationId(report.getReportDestinationId()))
                .status(report.getReportStatus() == null
                        ? getReportStatusNameByStatusId(report.getReportStatusId())
                        : report.getReportStatus().getStatus())
                .ackStatus(getAckStatusByAckCode(
                        report.getAckStatusId() == null ? "" : repository.getAckCodeByAckId(report.getAckStatusId())))
                .reportCategory(report.getReportCategory() == null ? "" : report.getReportCategory())

                .product(report.getReportProduct())
                .dueDate(report.getReportDateDue() == null ? null : getDate(report.getReportDateDue()))
                .centralReceiptDate(report.getCentralReceiptDate() == null ? null : getDate(report.getCentralReceiptDate()))
                .scheduledDate(report.getScheduledDate() == null ? null : getDate(report.getScheduledDate()))
                .acknowledgmentDate( report.getAcknowledgmentDate() == null ? null : getDate(report.getAcknowledgmentDate()))
                .reportDateSubmitted(report.getReportDateSubmitted() == null ? null : getDate(report.getReportDateSubmitted()))
                .reportDateApproved(report.getReportDateApproved() == null ? null : getDate(report.getReportDateApproved()))
                .reportDateTransmitted(report.getReportDateTransmitted() == null ? null : getDate(report.getReportDateTransmitted()))
                .reportGeneratedDate( report.getReportDateGenerated() == null ? null : getDate(report.getReportDateGenerated()))
                .mdnReceivedDate(report.getReportMdnReceivedDate() == null ? null : getDate(report.getReportMdnReceivedDate()))
                .submissionInitiatedDate(report.getReportDateSubmissionInitiated() == null
                        ? null
                        : getDate(report.getReportDateSubmissionInitiated()))
                .transmittedGatewayDate(report.getReportDateTransmittedGateway() == null
                        ? null
                        : getDate(report.getReportDateTransmittedGateway()))
                .documentDateAdded(
                        report.getDocumentDateAdded() == null ? null : getDate(report.getDocumentDateAdded()))
                .documentName(report.getDocumentFileName())
                .nonSubmissionReason(report.getReportNonSubmissionReason())
                .justificationTextEN(report.getReportJustificationTextEN())
                .approvalJustification(report.getReportApprovalJustification())
                .justification(report.getReportJustification())
                .timeFrame(report.getReportTimeFrame() == null ? null : report.getReportTimeFrame().split("\\.")[0])
                .submitNotes(report.getReportSubmitNotes())
                .versionType(report.getVersionType() == null ? null : report.getVersionType().getVersionType())
                .reportType(report.getReportType())
                //  .protectStudyInformation(report.getReportProtectStudyInformation())
                .protectConfidentiality(report.getReportProtectConfidentiality());
       if(report.getReportVersion() != null){
           reportModelBuilder.reportVersion(report.getReportVersion().contains("I") ? "Initial" : "Follow Up");
       }
       if(report.getCsrReportCase() != null){
           reportModelBuilder.reportSeriousness(report.getCsrReportCase().getCaseSeriousness() == null ? "" : report.getCsrReportCase().getCaseSeriousness());
       }
       return reportModelBuilder.build();
    }

    private String getLicenseCountryRegion(RecordModel report) {
        String licenseCountryRegion = "";
        String licenseCategory = "";
        String reportLicenseType = report.getLicenseNumberTypeId() == null
                ? ""
                : repository.getLicenseCodeType(report.getLicenseNumberTypeId());
        String licenseName = report.getLicenseName() == null ? "" : report.getLicenseName();
        if (!isNull(report.getLicenseCountryRegion())) {
            licenseCategory = report.getLicenseCountryRegion().getLicenseType().getLicenseCategory();
            licenseCountryRegion = report.getLicenseCountryRegion().getRegion() == null
                    ? report.getLicenseCountryRegion().getCountry().getCountryCode()
                    : report.getLicenseCountryRegion().getRegion().getRegionName();
        }
        String str;
        if (!licenseCountryRegion.isEmpty()) {
            str = licenseName + " | " + licenseCountryRegion + " | " + report.getLicenseNumber() + " | " +
                    licenseCategory;
        } else {
            //            str = licenseName + " | " + report.getLicenseNumber() + " | " + reportLicenseType;
            str = licenseName + " | | " + report.getLicenseNumber() + " |";
        }
        return str;
    }

    default CaseModel buildCaseModel(RecordModel recordModel) {
        return new CaseModelBuilder().caseID(recordModel.getId())
                .caseNumber(recordModel.getCaseNumber())
                .caseCountry(recordModel.getCaseCountry())
                .version(new VersionModelBuilder().version(recordModel.getVersion().substring(0, 1)).build())
                .build();
    }

    private String getAckStatusByAckCode(String ackCode) {
        switch (ackCode) {
            case "01":
                return POSITIVE_ACK.getStatus();
            case "02":
                return NEGATIVE_ACK.getStatus();
            case "03":
                return ACK_MDN_AWAITED.getStatus();
            default:
                return null;
        }
    }

    default String getReportDestinationByDestinationId(String destinationId) {
        return repository.getReportDestinationById(destinationId);
    }

    default String getDocumentTypeByRecordId(String reportId) {
        return repository.getDocumentTypeByRecordId(reportId).get(0).getReportDocumentType();
    }

    default List<RecordModel> getDocumentByRecordIdAndType(String reportId, String documentType) {
        return repository.getDocumentByRecordIdAndType(reportId, documentType);
    }

    default String getReportFormNameByFormId(String reportFormId) {
        return repository.getReportFormNameById(reportFormId);
    }

    default String getReportStatusNameByStatusId(String reportStatusId) {
        return repository.getReportStatusNameById(reportStatusId);
    }

    default List<String> getReportsNames(List<RecordModel> recordModels, Predicate<? super RecordModel> record) {
        return recordModels.stream()
                .filter(record)
                .map(RecordModel::getReportName)
                .collect(Collectors.toList())
                .stream()
                .map(r -> r.replaceAll("  ", " "))
                .collect(Collectors.toList());
    }

    private LocalDateTime getDate(String date) {
        if (date.contains("T")) {
            if (date.contains("+")) {
                return LocalDateTime.parse(date.substring(0, date.indexOf("+")));
            } else {
                return LocalDateTime.parse(date);
            }
        } else {return LocalDateTime.parse(date + "T00:00:00");}
    }
}