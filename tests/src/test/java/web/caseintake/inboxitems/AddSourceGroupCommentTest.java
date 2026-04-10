package web.caseintake.inboxitems;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SDGridInput;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeHeaderFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.List;

import static data.enums.caseintake.SDGridCheckbox.SEND_FOR_PROCESSING;
import static data.enums.caseintake.SDGridToggle.PROTECTED;
import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS;
import static data.enums.caseintake.StorageFileName.DUMMY_CIOMS1;
import static utils.FileUtil.getSdModelByFileName;

public class AddSourceGroupCommentTest extends CIBaseWebTest {
    private InboxComponentModel inbox;
    private String editedComment;

    @TmsLinks({@TmsLink("ELEM-25813"), @TmsLink("ELEM-25810"), @TmsLink("ELEM-12744"), @TmsLink("ELEM-25801"), @TmsLink("ELEM-27846")})
    @Description("Go to Inbox record owned by your user if Status = In Progress-> click \"Comment\" icon on the not " +
            "accepted Source Group-> type free text value-> click \"Save\" button-> click pencil button-> change " +
            "text in pop-up-> click \"Save\" button")
    @Test
    public void addSourceGroupCommentTest() {
        inbox = InboxItemsHelper.InboxItem.createGlobalEmailInboxItem();
        String initialComment = RandomUtil.getRandomString();
        editedComment = RandomUtil.getRandomString(80);
        SDDto sdDto1 = getSdModelByFileName(DUMMY_CIOMS);
        SDDto sdDto2 = getSdModelByFileName(DUMMY_CIOMS1);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new SwitchDocumentToProtectedFeature(inbox, sdDto1, sdDto2))
                .add(new AddNewSourceGroupFeature(inbox))
                .add(new AddDocumentToSourceGroupFeature(inbox, GROUP1, sdDto1.getFileName()))
                .add(new AddSourceGroupCommentFeature(inbox, GROUP1, initialComment))
                .add(new AddSourceGroupCommentFeature(inbox, GROUP1, editedComment))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new VerifySourceGroupCommentInViewModeFeature(inbox, GROUP1, editedComment))
                .add(new VerifySDGridInputsEnabledFeature(inbox, sdDto1, getDisabledInputs(), false))
                .add(new VerifyIntakeHeaderFeature(getIntake()))
                .trigger();
    }

    private List<SDGridInput> getDisabledInputs() {
        return List.of(SEND_FOR_PROCESSING, PROTECTED);
    }

    private InboxComponentModel getIntake() {
        return InboxComponentModel.builder()
                .id(inbox.getId())
                .comment(editedComment)
                .build();
    }
}
