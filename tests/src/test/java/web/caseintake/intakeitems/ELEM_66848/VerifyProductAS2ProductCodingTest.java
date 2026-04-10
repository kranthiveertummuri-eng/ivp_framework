package web.caseintake.intakeitems.ELEM_66848;

import web.caseintake.CIBaseWebTest;

public class VerifyProductAS2ProductCodingTest extends CIBaseWebTest {

//    @TmsLinks({@TmsLink("ELEM-68889")})
//    @Description("Product Information->Product Name as Reported->Auto-Snowflake logic")
//    @Test
//    public void verifyProductAS2ProductCodingTest() {
//        InboxItemModel inboxItemModel = InboxItemsHelper.InboxItem.createAs2EmaInboxItem();
//        UserModel user = UserHelper.UserClient.createUsGlobalIntakeUser_1();
//        add(new ChangeOwnerFromRecordFeature(inboxItemModel, user.getUserFullName()))
//                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
//                .add(new AcceptSourceGroupFeature(inboxItemModel, GROUP1))
//                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, user.getUserFullName()))
//                .add(new VerifyProductCodingBrowserColorFeature(inboxItemModel, 1, false, true))
//                .add(new VerifyProductCodingBrowserColorFeature(inboxItemModel, 2, false, false))
//                .add(new VerifyProductCodingBrowserColorFeature(inboxItemModel, 3, true, false))
//                .add(new VerifyProductCodingBrowserColorFeature(inboxItemModel, 4, false, false))
//                .trigger();
//    }
//
//    private SDModel getSDModel() {
//        return SDModel.builder()
//                .storageFileType("XML")
//                .documentStatus("Extracted")
//                .build();
//    }
}