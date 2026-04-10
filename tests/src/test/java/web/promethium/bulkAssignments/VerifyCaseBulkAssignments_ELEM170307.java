package web.promethium.bulkAssignments;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToFinal;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyCaseBulkAssignment_ELEM170307Impl;
import domain.web.featuresimpl.whole_test.promethium.VerifyIntakeBulkAssignment_ELEM169905Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class VerifyCaseBulkAssignments_ELEM170307 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-170307")})
    @Description("Security | CP - Case-FN | Verify logged in user is able to assign FN case records back to QU, when record BU & User BU is same")
    @Test(groups = {"ELEM-170307", "Formal", "V9", "Promethium"})
    public void verifyCaseBulkAssignments_ELEM170307Test() {
        String searchText = getCaseModel1().getCaseNumber().substring(0,getCaseModel1().getCaseNumber().lastIndexOf("-"));
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();

        //Move Case - 001 to finalization Stage
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel1().getCaseId())).trigger();
        add(new RouteCaseFromDataEntryToFinal()).trigger();

        //Move Case - 002 to finalization Stage
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel2().getCaseId())).trigger();
        add(new RouteCaseFromDataEntryToFinal()).trigger();

        //Move Case - 003 to finalization Stage
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel3().getCaseId())).trigger();
        add(new RouteCaseFromDataEntryToFinal()).trigger();

        //Move Case - 004 to finalization Stage
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel4().getCaseId())).trigger();
        add(new RouteCaseFromDataEntryToFinal()).trigger();

        //Impl Class
        add(new VerifyCaseBulkAssignment_ELEM170307Impl(searchText, List.of(getCaseModel1(), getCaseModel2(), getCaseModel3(), getCaseModel4())))
                .trigger();
    }

    private CaseComponentModel getCaseModel1() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel2() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE02").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel3() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE03").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE03").getCSR_NUMBER().get(0)))
                .build();
    }

    private CaseComponentModel getCaseModel4() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE04").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-170307-CASE04").getCSR_NUMBER().get(0)))
                .build();
    }
}
