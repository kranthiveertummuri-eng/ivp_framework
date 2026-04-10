package reporting;


import org.aeonbits.owner.Config;


@Config.Sources({"classpath:${env}.properties" // mention the property file name
})
public interface Environment extends Config {

    @Key("env_url")
    String getEnvUrl();

    @Key("ci_namespace")
    String getCINameSpace();

    @Key("core_namespace")
    String getCoreNameSpace();

    @Key("cs_namespace")
    String getCsNameSpace();

    @Key("admin_user_name")
    String getAdminUserName();

    @Key("admin_password")
    String getAdminPassword();

    @Key("cp_supervisor_user_name")
    String getCpSupervisorUserName();

    @Key("cp_supervisor_password")
    String getCpSupervisorPassword();

    @Key("cp_supervisor_full_name")
    String getCpSupervisorFullName();

    @Key("de_cp_supervisor_user_name")
    String getDeCpSupervisorUserName();

    @Key("de_cp_supervisor_password")
    String getDeCpSupervisorPassword();

    @Key("de_cp_supervisor_full_name")
    String getDeCpSupervisorFullName();

    @Key("eu_pdm_user_name")
    String getEUPdmUserName();

    @Key("eu_pdm_full_name")
    String getEUPdmFullName();

    @Key("eu_pdm_password")
    String getEUPdmPassword();

    @Key("cp_user_name")
    String getCPUserName();

    @Key("cp_password")
    String getCPPassword();

    @Key("data_entry_user_name")
    String getDataEntryUserName();

    @Key("data_entry_password")
    String getDataEntryPassword();

    @Key("integration_user_name")
    String getIntegrationUserName();

    @Key("integration_password")
    String getIntegrationPassword();

    @Key("client_id")
    String getClientId();

    @Key("client_secret")
    String getClientSecret();

    @Key("us_global_email")
    String getGlobalBUEmail();

    @Key("it_affiliate_email")
    String getAffiliateITEmail();

    @Key("us_global_supervisor")
    String getUsGlobalSupervisorUsername();

    @Key("us_global_supervisor_full_name")
    String getUsGlobalSupervisorFullName();

    @Key("us_global_supervisor_password")
    String getUsGlobalSupervisorPassword();

    @Key("us_data_entry_user")
    String getUsDataEntryUsername();

    @Key("us_data_entry_user_full_name")
    String getUsDataEntryFullName();

    @Key("us_data_entry_user_password")
    String getUsDataEntryPassword();

    @Key("medical_review_user")
    String getMedicalReviewUsername();

    @Key("medical_review_user_full_name")
    String getMedicalReviewUserFullName();

    @Key("medical_review_user_password")
    String getMedicalReviewUserPassword();

    @Key("finalisation_user")
    String getFinalisationUsername();

    @Key("finalisation_user_full_name")
    String getFinalisationUserFullName();

    @Key("finalisation_user_password")
    String getFinalisationUserPassword();

    @Key("us_submissionIST_user")
    String getSubmissionISTUsername();

    @Key("us_submissionIST_user_full_name")
    String getSubmissionISTUserFullName();

    @Key("us_submissionIST_user_password")
    String getSubmissionISTUserPassword();

    @Key("us_submissionPDT_user")
    String getSubmissionPDTUsername();

    @Key("us_submissionPDT_user_full_name")
    String getSubmissionPDTUserFullName();

    @Key("us_submissionPDT_user_password")
    String getSubmissionPDTUserPassword();

    @Key("us_submission_user")
    String getSubmissionUsername();

    @Key("us_submission_user_full_name")
    String getSubmissionUserFullName();

    @Key("us_submission_user_password")
    String getSubmissionUserPassword();

    @Key("us_global_supervisor_read_only")
    String getUsGlobalSupervisorReadOnlyUsername();

    @Key("us_global_supervisor_full_name_read_only")
    String getUsGlobalSupervisorReadOnlyFullName();

    @Key("us_global_supervisor_password_read_only")
    String getUsGlobalSupervisorReadOnlyPassword();

    @Key("us_global_user1")
    String getUsGlobalUsername1();

    @Key("us_global_user1_full_name")
    String getUsGlobalUserFullName1();

    @Key("us_global_user1_password")
    String getUsGlobalUserPassword1();

    @Key("us_global_user2")
    String getUsGlobalUsername2();

    @Key("us_global_user2_full_name")
    String getUsGlobalUserFullName2();

    @Key("us_global_user2_password")
    String getUsGlobalUserPassword2();

    @Key("us_global_user3")
    String getUsGlobalUsername3();

    @Key("us_global_user3_full_name")
    String getUsGlobalUserFullName3();

    @Key("us_global_user3_password")
    String getUsGlobalUserPassword3();

    @Key("it_affiliate_supervisor")
    String getItAffiliateSupervisorUsername();

    @Key("it_affiliate_supervisor_full_name")
    String getItAffiliateSupervisorFullName();

    @Key("it_affiliate_supervisor_password")
    String getItAffiliateSupervisorPassword();

    @Key("aga_americium_user_name")
    String getAqaAmericiumUsername();

    @Key("aga_americium_name")
    String getAqaAmericiumName();

    @Key("aga_americium_user_password")
    String getAqaAmericiumUserPassword();

    @Key("aga_americium_read_only_user_name")
    String getAqaAmericiumReadOnlyUsername();

    @Key("aga_americium_read_only_user")
    String getAqaAmericiumReadOnlyUser();

    @Key("aga_americium_user_read_only_password")
    String getAqaAmericiumReadOnlyUserPassword();

    @Key("it_affiliate_user1")
    String getItAffiliateUsername1();

    @Key("it_affiliate_user1_full_name")
    String getItAffiliateUserFullName1();

    @Key("it_affiliate_user1_password")
    String getItAffiliateUserPassword1();

    @Key("it_affiliate_user2")
    String getItAffiliateUsername2();

    @Key("it_affiliate_user2_full_name")
    String getItAffiliateUserFullName2();

    @Key("it_affiliate_user2_password")
    String getItAffiliateUserPassword2();

    @Key("ca_affiliate_user")
    String getCaAffiliateUsername();

    @Key("ca_affiliate_user_full_name")
    String getCaAffiliateUserFullName();

    @Key("ca_affiliate_user_password")
    String getCaAffiliateUserPassword();

    @Key("africa_global_email")
    String getGlobalAfricaBUEmail();

    @Key("africa_global_user1")
    String getAfricaGlobalIntakeUsername1();

    @Key("africa_global_user1_full_name")
    String getAfricaGlobalIntakeUserFullName1();

    @Key("africa_global_user1_password")
    String getAfricaGlobalIntakeUserPassword1();

    @Key("africa_global_user2")
    String getAfricaGlobalIntakeUsername2();

    @Key("africa_global_user2_full_name")
    String getAfricaGlobalIntakeUserFullName2();

    @Key("africa_global_user2_password")
    String getAfricaGlobalIntakeUserPassword2();

    @Key("africa_global_supervisor")
    String getAfricaSupervisorName();

    @Key("africa_global_supervisor_full_name")
    String getAfricaGlobalSupervisorFullName();

    @Key("africa_global_supervisor_password")
    String getAfricaGlobalSupervisorPassword();

    @Key("asia_global_email")
    String getGlobalAsiaBUEmail();

    @Key("asia_global_user1")
    String getAsiaGlobalIntakeUsername1();

    @Key("asia_global_user1_full_name")
    String getAsiaGlobalIntakeUserFullName1();

    @Key("asia_global_user1_password")
    String getAsiaGlobalIntakeUserPassword1();

    @Key("asia_global_user2")
    String getAsiaGlobalIntakeUsername2();

    @Key("asia_global_user2_full_name")
    String getAsiaGlobalIntakeUserFullName2();

    @Key("asia_global_user2_password")
    String getAsiaGlobalIntakeUserPassword2();

    @Key("asia_global_supervisor")
    String getAsiaSupervisorName();

    @Key("asia_global_supervisor_full_name")
    String getAsiaGlobalSupervisorFullName();

    @Key("asia_global_supervisor_password")
    String getAsiaGlobalSupervisorPassword();
}
