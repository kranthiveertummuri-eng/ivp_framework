package web.caseintake.intakeitems.ELEM_57390;

import web.caseintake.CIBaseWebTest;

public class VerifyProductSharingGroupTest extends CIBaseWebTest {
//    UserModel userModel;
//
//    @TmsLinks({@TmsLink("ELEM-58019")})
//    @Description("Verify that Product sharing added to Intake Item")
//    @Test (enabled = false)
//    public void verifyProductSharingGroupTest() {
//        InboxItemModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
//
//        userModel = UserHelper.UserClient.createUsGlobalIntakeUser_1();
//        UserModel supervisorModel = UserHelper.UserClient.createUsGlobalIntakeSupervisorUser();
//        UserModel asiaUserModel = UserHelper.UserClient.createAsiaGlobalIntakeUser_1();
//
//        add(new FillCaseOverviewComponentFeature(intake, getCaseOverviewModel()))
//                .add(new VerifySecurityGroupFeature(intake, true, List.of(getUserSecurityModel(), getDefaultGroupSecurityModel())))
//                .add(new FillProductUsingManualBrowserFeature(intake, getProductModel(), true))
//                .add(new VerifySecurityGroupFeature(intake, true, List.of(getUserSecurityModel(), getSuspectGroupSecurityModel())))
//                .add(new FillProductUsingManualBrowserFeature(intake, getWhoDRUGProductModel(), false))
//                .add(new VerifySecurityGroupFeature(intake, true, List.of(getUserSecurityModel(), getConcomitantGroupSecurityModel(), getSuspectGroupSecurityModel())))
//                .add(new LoginAsUser(supervisorModel))
//                .add(new VerifyIsIntakeDisplayedFeature(intake, true))
//                .add(new LoginAsUser(asiaUserModel))
//                .add(new VerifyIsIntakeDisplayedFeature(intake, false))
//                .trigger();
//    }
//
//    private CaseOverviewModel getCaseOverviewModel() {
//        return CaseOverviewModel.builder()
//                .caseCategory(SPONTANEOUS)
//                .build();
//    }
//
//    private ProductComponentModel getProductModel() {
//        return ProductComponentModel.builder()
//                .productNameAsReported(WONDER_DRUG_US)
//                .productType(SUSPECT)
//                .build();
//    }
//
//    private ProductComponentModel getWhoDRUGProductModel() {
//        return ProductComponentModel.builder()
//                .productNameAsReported(A_D_WORLDWIDE)
//                .productType(CONCOMITANT)
//                .build();
//    }
//
//    private SecurityGroupModel getUserSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("All")
//                .rowCause("Owner")
//                .name(userModel.getUserFullName())
//                .build();
//    }
//
//    private SecurityGroupModel getDefaultGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__business_unit_queue__c")
//                .name(ENV.getUsGlobalBuName())
//                .build();
//    }
//
//    private SecurityGroupModel getSuspectGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__csr_product__c")
//                .name(ENV.getUsGlobalBuName() + " PG-001")
//                .build();
//    }
//
//    private SecurityGroupModel getConcomitantGroupSecurityModel() {
//        return SecurityGroupModel.builder()
//                .accessLevel("Edit")
//                .rowCause(ENV.getCINameSpace() + "__csr_product__c")
//                .name(ENV.getUsGlobalBuName() + " PG-WHO-001")
//                .build();
//    }
}


