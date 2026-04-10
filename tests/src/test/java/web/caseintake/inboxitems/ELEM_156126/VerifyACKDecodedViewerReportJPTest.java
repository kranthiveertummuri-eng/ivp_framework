package web.caseintake.inboxitems.ELEM_156126;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.picklists.TransmissionACKSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyACKPreviewTranslatedFieldsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.tuple.Triple;
import org.testng.annotations.Test;
import repository.e2b.E2BR3;
import util.e2b.E2BXmlDeserializer;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3PMDAForm;
import static utils.FileUtil.getFileByName;

public class VerifyACKDecodedViewerReportJPTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;

    @TmsLinks({@TmsLink("ELEM-125311")})
    @Description("Japan | CI | E2B | ACK_DECODED_VIEWER_REPORT Translated | AA : All Icsr loaded into System")
    @Test(groups = {"ELEM-125311", "SanityV7", "Japan"})
    public void verifyACKDecodedViewerReportJPTest() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        File file = getUniqueE2bR3PMDAForm("PMDA.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File fileR3 = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        E2BR3 e2BR3 = E2BXmlDeserializer.deserializeR3Xml(fileR3);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE))
                .add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .triggerWithoutLogin();
        add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(inboxItemModel))
                .add(new NavigateToInbox_Impl(inboxItemModel.getId()))
                .add(new VerifyACKPreviewTranslatedFieldsFeature(ACKStatus.POSITIVE_ACK.getName(), getTranslatedValues(), getExpectedR3AckDataAll(e2BR3)))
                .triggerWithoutLogin();
    }

    private List<Triple<String, String, String>> getExpectedR3AckDataAll(E2BR3 e2BR3) {
        List<Triple<String, String, String>> expectedData = new ArrayList<>();
        expectedData.add(Triple.of("承認バッチ番号", "ACK.M.1", "#"));
        expectedData.add(Triple.of("確認応答バッチ送信者識別子", "ACK.M.2", e2BR3.getReceiver().getDevice().getId().getExtension()));
        expectedData.add(Triple.of("確認応答バッチ受信者識別子", "ACK.M.3", e2BR3.getSender().getDevice().getId().getExtension()));
        expectedData.add(Triple.of("一括送信の確認日", "ACK.M.4", "#"));
        expectedData.add(Triple.of("ICSR バッチ番号", "ACK.A.1", e2BR3.getId().getExtension()));
        expectedData.add(Triple.of("受信確認ローカル メッセージ番号", "ACK.A.2", "#"));
        expectedData.add(Triple.of("ICSR一括送信日", "ACK.A.3", "#"));
        expectedData.add(Triple.of("送信確認コード", "ACK.A.4", TransmissionACKSnowflake.ALL_ICSR_LOADED.getLabelLocalized()));

        expectedData.add(Triple.of("ICSR メッセージ番号", "ACK.B.r.1", e2BR3.getPorrIn049016UV().get(0).getId().getExtension()));
        expectedData.add(Triple.of("ローカルレポート番号", "ACK.B.r.2", "#"));
        expectedData.add(Triple.of("ICSR メッセージ ACK 受信者", "ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension()));
        expectedData.add(Triple.of("ICSR メッセージ ACK 送信者", "ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension()));
        expectedData.add(Triple.of("ICSR メッセージの作成日", "ACK.B.r.5", "#"));
        expectedData.add(Triple.of("ICSR メッセージの確認コード", "ACK.B.r.6", TransmissionACKSnowflake.ALL_ICSR_LOADED.getLabelLocalized()));
        expectedData.add(Triple.of("エラー/警告メッセージまたはコメント", "ACK.B.r.7", "#"));
        return expectedData;
    }

    private List<String> getTranslatedValues() {
        return List.of("エレメント/ クライア\nントのロゴ",
                "ファイルタイプ",
                "レポートの種類",
                "日にち\n実行時間",
                "確認レポート",
                "バッチ確認",
                "最初の\nICSR\nメッセージ確認応答"
        );
    }
}
