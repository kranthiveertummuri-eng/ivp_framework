package web.caseintake.intakeitems.ELEM_62171;

import data.dto.InvalidSDJustificationDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeUploadedDocumentStatusFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDefaultDocumentValidityStatusFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyDocumentValidityStatusFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.assertj.core.internal.bytebuddy.utility.RandomString;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class VerifyMarkingDocumentStatusUploadedInboxAS2Test extends CIBaseWebTest {

    private final String JUSTIFICATION = RandomString.make(7);
    private InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-61510")})
    @Description("To mark uploaded file via AS2 as Invalid (Valid) and hide (make visible) it on Attachment section")
    @Test
    public void verifyInvalidIntakeDocumentUploadedFromAS2Test() {
        File file = getUniqueE2bPviForm();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, SDDto.builder()
                        .storageFileType("XML")
                        .documentStatus("Extracted")
                        .build()))
                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyDefaultDocumentValidityStatusFeature(inboxItemModel, getSDModel1()))
                .add(new ChangeUploadedDocumentStatusFeature(inboxItemModel, getSDModel1(), true, getOtherModel()))
                .add(new VerifyDocumentValidityStatusFeature(inboxItemModel, getSDModel1(), getOtherModel()))
                .trigger();
    }

    private SDDto getSDModel1() {
        String fileName = StringUtils.replace(inboxItemModel.getFileName(), ".xml", "_001.xml");
        return SDDto.builder()
                .fileName(fileName)
                .build();
    }


    private InvalidSDJustificationDto getOtherModel() {
        return InvalidSDJustificationDto.builder()
                .other(JUSTIFICATION)
                .build();
    }
}