package web.Technetium.Japan.InboxItem;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import domain.web.featuresimpl.japan.caseintake.inboxitem.VerifyAckAllFormPreviewFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.util.ArrayList;
import java.util.List;

public class ELEM_125322_VerifyACKTranslatedForPartialAcceptance extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-125322")})
    @Description("Japan | CI | E2B | ACK_DECODED_VIEWER_REPORT Translated | AE : Partial Acceptance")
    @Test(groups = {"ELEM-125322", "Regression", "V7.2.1", "Japan", "CI"})
    public void ELEM_125322_VerifyACKTranslatedForPartialAcceptance() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItem.createPMDAInboxRecord("ELEM-125322.xml");

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.JP_USER))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);

        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.JP_USER);
        Assert.assertEquals(intakes.size(), 2, "Expected 2 intakes, but found " + intakes.size());

        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new MarkIntakeInvalidFeature(InboxInvalidReason.EVENT_INFORMATION_MISSING, false))
                .triggerWithoutLogin();

        add(new VerifyAckAllFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedData(), UserType.JP_USER))
                .triggerWithoutLogin();
    }

    private List<String> expectedData() {
        List<String> data=new ArrayList<>();
        data.add("エレメント/ クライア");
        data.add("ファイルタイプ");
        data.add("レポートの種類");
//        data.add("日にち");
        data.add("日にち/ 実行時間");
        data.add("確認レポート");
        data.add("バッチ確認");
        data.add("承認バッチ番号");
        data.add("確認応答バッチ送信者識別子");
        data.add("確認応答バッチ受信者識別子");
        data.add("一括送信の確認日");
        data.add("ICSR バッチ番号");
        data.add("受信確認ローカル メッセージ番号");
        data.add("ICSR一括送信日");
        data.add("送信確認コード");
//        data.add("最初の");
        data.add("最初の ICSR メッセージ確認応答");
        data.add("要素名");
        data.add("要素番号");
        data.add("データ");
        data.add("ICSR メッセージ番号");
        data.add("ローカルレポート番号");
        data.add("ICSR メッセージ ACK 受信者");
        data.add("ICSR メッセージ ACK 送信者");
        data.add("ICSR メッセージの作成日");
        data.add("ICSR メッセージの確認コード");
        data.add("エラー/警告メッセージまたはコメント");
        data.add("部分的に受領、すべての ICSR がシステムにロードされたわけではない");
        return data;
    }
}
