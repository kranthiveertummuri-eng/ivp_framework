package web.caseintake.intakeitems.print.ELEM_97145;

import data.dto.PrintDto;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.ClosePrintReportWindowFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.IntakeItemsHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.salesforce.UserModel;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;

import java.util.ArrayList;
import java.util.List;

import static data.picklists.CountrySnowflake.US;
import static data.enums.caseintake.ProductEncodingTerms.TEST;

public class VerifyParentPatientDateOnPrintReportYYYYTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-99352")})
    @Description("Date and Time Format Update | CI & CP | Print | Partial Date -> yyyy | Parent, Patient")
    @Test(groups = {"Regression", "Formal"})
    public void verifyParentPatientDateOnPrintReportYYYYTest() {
        UserModel cpUser = new ConsumerUserDataRepo().getCPSupervisorUser();
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillParentComponentFeature(intake, getParentModel()))
                .add(new OpenParentRelatedListFeature(intake))
                .add(new FillParentProductHistoryFeature(intake, getProductHistoryModel()))
                .add(new FillParentMedicalHistoryFeature(intake, getMedicalHistoryModel()))
                .add(new CloseSection(intake))
                .add(new FillPatientComponentFeature(intake,getPatientModel()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new FillPatientProductHistoryFeature(intake, getProductHistoryModel()))
                .add(new FillPatientMedicalHistoryFeature(intake, getMedicalHistoryModel()))
                .add(new FillPatientLabTestFeature(intake, getLabTestModel()))
                .add(new CloseSection(intake))
                .add(new FillCaseOverviewComponentFeature(intake, getCaseModel()))
                .add(new FillStudyComponentUsingBrowserFeature(intake, getStudyModel(), 0))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .add(new GeneratePrintReportFeature(intake, false))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(false)))
                .add(new ClosePrintReportWindowFeature())
                .add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(true)))
                .trigger();

        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());

        add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(true)))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, true, false))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(true)))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, false, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(false)))
                .add(new ClosePrintReportWindowFeature())
                .add(new GenerateCasePrintFeature(caseModel, false, false))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel(false)))
                .add(new ClosePrintReportWindowFeature())
                .triggerCP(cpUser);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }
    private ParentComponentModel getParentModel() {
        return ParentComponentModel.builder().
                dateOfBirth("#####1980").gender("Female")
                .lastMenstrualPeriod("#####1999")
                .pregnant("Yes")
                .dueDate("#####2000")
                .build();
    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder().
        firstName("DATE").lastName("FORMAT")
                .dateOfBirth("#####2000").gender("Female")
                .lastMenstrualPeriod("#####2020")
                .pregnant("Yes")
                .dueDate("#####2021")
                .build();
    }

    private StudyComponentModel getStudyModel() {
        return StudyComponentModel.builder()
                .protocolId("IVP001")
                .build();
    }

    private ProductComponentModel getProductHistoryModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .startDate("#####2020")
                .endDate("#####2020")
                .build();
    }

    private ProductComponentModel getMedicalHistoryModel() {
        return ProductComponentModel.builder()
                .startDate("#####2018").endDate("#####2019")
                .conditionAsReported(EventEncodingTerms.FEVER)
                .build();
    }
    private PatientLabTestComponentModel getLabTestModel() {
        return PatientLabTestComponentModel.builder()
                .testName(EventEncodingTerms.FEVER)
                .labTestDate("#####2020")
                .build();
    }
    private List<PrintDto> getVerifyPrintModel(boolean isProtected){
        List<PrintDto> model=new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "Date of Birth", isProtected ? "PROTECTED" : "2000"));
        model.add(new PrintDto("Patient > Patient Details", "Last Menstrual Period", "2020"));
        model.add(new PrintDto("Patient > Patient's Pregnancy", "Due Date", "2021"));
        model.add(new PrintDto("Patient > Patient's Medical History - 1", "Start Date", "2018"));
        model.add(new PrintDto("Patient > Patient's Medical History - 1", "End Date", "2019"));
        model.add(new PrintDto("Patient > Patient's Product History - 1", "Start Date", "2020"));
        model.add(new PrintDto("Patient > Patient's Product History - 1", "End Date", "2020"));
        model.add(new PrintDto("Patient > Lab Results - 1", "Lab Test Date", "2020"));
        model.add(new PrintDto("Parent > Parent Details - 1", "Date of Birth", isProtected ? "PROTECTED": "1980"));
        model.add(new PrintDto("Parent > Parent Details - 1", "Last Menstrual Period", "1999"));
        model.add(new PrintDto("Parent > Parent's Pregnancy - 1", "Due Date", "2000"));
        model.add(new PrintDto("Parent > Parent's Medical History - 1", "Start Date", "2018"));
        model.add(new PrintDto("Parent > Parent's Medical History - 1", "End Date", "2019"));
        model.add(new PrintDto("Parent > Parent's Product History - 1", "Start Date", "2020"));
        model.add(new PrintDto("Parent > Parent's Product History - 1", "End Date", "2020"));
        return model;
    }
}