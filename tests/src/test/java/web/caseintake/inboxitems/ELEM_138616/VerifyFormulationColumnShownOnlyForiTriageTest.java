package web.caseintake.inboxitems.ELEM_138616;

import data.constans.UIStrings;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.StorageFileName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxitems.SearchForInboxFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyFormulationColumnShownOnlyForiTriageTest extends CIBaseWebTest {
    InboxComponentModel iTriageInboxItemModel;

    @TmsLinks({@TmsLink("ELEM-137602")})
    @Description("CI | iTriage | Verify \"Formulation\" field displays in the SG Grid for iTriage Inbox and not for other Inboxes")
    @Test(groups = {"ELEM-137602", "Regression", "Sanity", "SanityV7"})
    public void verifyFormulationColumnForITriageTest() {
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3.xml");
        iTriageInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new SearchForInboxFeature(iTriageInboxItemModel, ItemsCategory.GENERAL, false))
                .add(new SearchForInboxFeature(iTriageInboxItemModel, ItemsCategory.TRIAGE, true))
                .add(new VerifySDTableColumnsFeature(iTriageInboxItemModel, getSDModel(), getColumnsForItriage()))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        InboxComponentModel r3emaInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(r3emaInboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(r3emaInboxItemModel, getSDModel2()))
                .add(new VerifySDTableColumnsFeature(r3emaInboxItemModel, getSDModel2(), getOtherColumns()))
                .triggerWithoutLogin();
        logOut();
        InboxComponentModel emailInboxItem = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        add(new ChangeOwnerFromRecordFeature(emailInboxItem, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyInboxHeaderFeature(emailInboxItem))
                .add(new VerifySDTableColumnsFeature(emailInboxItem, getSdModelByFileName(DUMMY_CIOMS), getOtherColumns()))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_1);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(StringUtils.replace(iTriageInboxItemModel.getFileName(), ".xml", "_001.xml"))
                .documentValidity("case safety report")
                .triageStatus("Triage Pending")
                .formulation("SOLUTION FOR INJECTION")
                .build();
    }

    private SDDto getSDModel2() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private List<String> getColumnsForItriage() {
        return List.of(
                "File Name",
                "Safety Report Id",
                "Company Number",
                "Primary Event",
                "Primary Suspect Product",
                "Formulation",
                "Generic Name",
                "Primary Reporter Country",
                "Document Status",
                "Triage Status");
    }
    private List<String> getOtherColumns() {
        return List.of(UIStrings.FILE_NAME,
                UIStrings.CREATED_DATE,
                UIStrings.DOCUMENT_STATUS);
    }
}