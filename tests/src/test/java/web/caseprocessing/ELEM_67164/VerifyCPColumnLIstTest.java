package web.caseprocessing.ELEM_67164;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.VerifyArchiveCPColumnFeature;
import domain.web.featuresimpl.caseprocessing.VerifyArchivePopulationColumnsCPFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;
import java.util.stream.Collectors;

import static data.enums.caseintake.ItemColumns.*;

public class VerifyCPColumnLIstTest extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-67836"), @TmsLink("ELEM-67856")})
    @Description("Additional columns for case archive in CP worklist")
    @Test
    public void verifyArchiveColumnsTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING))
                .add(new VerifyArchiveCPColumnFeature(getColumnList()))
                .add(new VerifyArchivePopulationColumnsCPFeature(getArchivedCase(), getColumnList(), true))
                .add(new VerifyArchivePopulationColumnsCPFeature(getNotArchivedCase(), getColumnList(), false))
                .trigger();
    }

    private List<String> getColumnList() {
        return List.of(ARCHIVED, ARCHIVE_DATE, ARCHIVE_JUSTIFICATION, ARCHIVE_JUSTIFICATION_OTHER)
                .stream().map(d -> d.getName()).collect(Collectors.toList());
    }

    private InboxComponentModel getArchivedCase() {
        return InboxComponentModel.builder()
                .caseItem(SOQLHelpers.getCPItemNumber(true))
                .build();
    }

    private InboxComponentModel getNotArchivedCase() {
        return InboxComponentModel.builder()
                .caseItem(SOQLHelpers.getCPItemNumber(false))
                .build();
    }
}
