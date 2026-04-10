package helpers;

import org.aeonbits.owner.Config;

@Config.Sources({"classpath:EnvironmentProperties/${env}.properties"})

public interface Environment extends Config {

    @Key("sf_url")
    String getEnvUrl();

    @Key("release")
    String getRelease();

    @Key("ci_namespace")
    String getCINameSpace();

    @Key("core_namespace")
    String getCoreNameSpace();

    @Key("cs_namespace")
    String getCSNameSpace();

    @Key("us_global_email")
    String getGlobalBUEmail();
    @Key("jp_global_email")
    String getJpBuEmail();

    @Key("it_affiliate_email")
    String getAffiliateITEmail();

    @Key("ca_affiliate_email")
    String getAffiliateCAEmail();

    @Key("US_GBL_INTAKE_SUP_USERNAME")
    String getUsGlobalSupervisorUsername();

    @Key("US_GBL_INTAKE_SUP_PASSWORD")
    String getUsGlobalSupervisorPassword();

    @Key("US_GBL_INTAKE_READ_USERNAME")
    String getUsGlobalSupervisorReadOnlyUsername();

    @Key("US_GBL_INTAKE_READ_PASSWORD")
    String getUsGlobalSupervisorReadOnlyPassword();

    @Key("US_GBL_INTAKE_USER1_USERNAME")
    String getUsGlobalUsername1();

    @Key("US_GBL_INTAKE_USER1_PASSWORD")
    String getUsGlobalUserPassword1();

    @Key("US_GBL_INTAKE_USER2_USERNAME")
    String getUsGlobalUsername2();

    @Key("US_GBL_INTAKE_USER2_PASSWORD")
    String getUsGlobalUserPassword2();

    @Key("US_GBL_INTAKE_USER3_USERNAME")
    String getUsGlobalUsername3();

    @Key("US_GBL_INTAKE_USER3_PASSWORD")
    String getUsGlobalUserPassword3();

    @Key("US_DATA_ENTRY_USER1_USERNAME")
    String getDEUser();

    @Key("US_DATA_ENTRY_USER1_PASSWORD")
    String getDEPassword();

    @Key("FR_CP_SUPR_USER_USERNAME")
    String getFRUser();

    @Key("FR_CP_SUPR_USER_PASSWORD")
    String getFRPassword();

    @Key("DE_CP_SUPR_USER_USERNAME")
    String getGermanyUser();

    @Key("DE_CP_SUPR_USER_PASSWORD")
    String getGermanyPassword();

    @Key("US_SPONSOR_OVERSIGHT_USERNAME")
    String getCPSponsorUser();

    @Key("US_SPONSOR_OVERSIGHT_PASSWORD")
    String getCPSponsorPassword();

    @Key("US_CP_READ_ONLY_USERNAME")
    String getCPReadOnlyUser();

    @Key("US_CP_READ_ONLY_PASSWORD")
    String getCPReadOnlyPassword();

    @Key("US_UNBLINDING_USER_USERNAME")
    String getCPUnblindingUser();

    @Key("US_UNBLINDING_USER_PASSWORD")
    String getCPUnblindingPassword();

    @Key("US_CP_SUPR_USER_USERNAME")
    String getCPSupervisorUser();

    @Key("US_CP_SUPR_USER_PASSWORD")
    String getCPSupervisorPassword();

    @Key("it_affiliate_supervisor")
    String getItAffiliateSupervisorUsername();

    @Key("it_affiliate_supervisor_password")
    String getItAffiliateSupervisorPassword();

    @Key("ca_affiliate_supervisor")
    String getCAAffiliateSupervisorUsername();

    @Key("ca_affiliate_user1")
    String getCAAffiliateUsername1();

    @Key("ca_affiliate_user1_password")
    String getCAAffiliateUserPassword1();

    @Key("ca_affiliate_supervisor_password")
    String getCAAffiliateSupervisorPassword();

    @Key("it_affiliate_user1")
    String getItAffiliateUsername1();

    @Key("it_affiliate_user1_password")
    String getItAffiliateUserPassword1();

    @Key("it_affiliate_user2")
    String getItAffiliateUsername2();

    @Key("it_affiliate_user2_password")
    String getItAffiliateUserPassword2();

    @Key("africa_global_email")
    String getGlobalAfricaBUEmail();

    @Key("africa_global_user1")
    String getAfricaGlobalIntakeUsername1();

    @Key("africa_global_user1_password")
    String getAfricaGlobalIntakeUserPassword1();

    @Key("africa_global_user2")
    String getAfricaGlobalIntakeUsername2();

    @Key("africa_global_user2_password")
    String getAfricaGlobalIntakeUserPassword2();

    @Key("africa_global_supervisor")
    String getAfricaSupervisorName();

    @Key("africa_global_supervisor_password")
    String getAfricaGlobalSupervisorPassword();

    @Key("asia_global_email")
    String getGlobalAsiaBUEmail();

    @Key("asia_global_user1")
    String getAsiaGlobalIntakeUsername1();

    @Key("asia_global_user1_password")
    String getAsiaGlobalIntakeUserPassword1();

    @Key("asia_global_user2")
    String getAsiaGlobalIntakeUsername2();

    @Key("asia_global_user2_password")
    String getAsiaGlobalIntakeUserPassword2();

    @Key("asia_global_supervisor")
    String getAsiaSupervisorName();

    @Key("asia_global_supervisor_password")
    String getAsiaGlobalSupervisorPassword();

    @Key("SYSTEM_ADMIN_USER_USERNAME")
    String getAdminUserName();

    @Key("SYSTEM_ADMIN_USER_PASSWORD")
    String getAdminPassword();

    @Key("box_client_id")
    String getClientId();

    @Key("box_client_secret")
    String getClientSecret();

    @Key("box_x-ivp-user-id")
    String getIvpUserId();

    @Key("box_x-ivp-pte-code")
    String getIvpPteCode();

    @Key("mulesoft_env")
    String getEnv();

    @Key("us_global_email_box_path")
    String getUsGlobalEmailBoxPath();

    @Key("it_affiliate_email_box_path")
    String getItAffiliateEmailBoxPath();

    @Key("ca_affiliate_email_box_path")
    String getCAAffiliateEmailBoxPath();

    @Key("e2b_r2_box_path")
    String getE2bR2BoxPath();

    @Key("e2b_r3_box_path")
    String getE2bR3BoxPath();

    @Key("e2b_r2_plus_box_path")
    String getE2bR2PlusBoxPath();

    @Key("e2b_r2_ema_box_path")
    String getE2bEmaBoxPath();

    @Key("e2b_pvi_box_path")
    String getE2bPviBoxPath();

    @Key("e2b_r2_plus_new_box_path_bp_pixel")
    String getE2bR2PlusNewBoxPath();

    @Key("e2b_pvi_new_box_path_bp_nvrtis")
    String getE2bPviNewBoxPath();

    @Key("e2b_r3_ema_new_box_path_bp_gsk")
    String getE2bR3EMANewBoxPath();

    @Key("e2b_r2_ema_new_box_path_cde_test")
    String getE2bR2EmaNewBoxPath();

    @Key("e2b_r2_fda_box_path_bp_snfi")
    String getE2bR2FDANewBoxPath();

    @Key("r2_fda_sender")
    String getR2Sender();

    @Key("r2_fda_receiver")
    String getR2Receiver();

    @Key("r3_ema_sender")
    String getR3Sender();

    @Key("r3_ema_receiver")
    String getR3Receiver();

    @Key("r2_plus_sender")
    String getR2PlusSender();

    @Key("r2_plus_receiver")
    String getR2PlusReceiver();

    @Key("r2_ema_sender")
    String getEmaSender();

    @Key("r2_ema_receiver")
    String getEmaReceiver();

    @Key("r2_collect_sender")
    String getCollectSender();

    @Key("r2_collect_receiver")
    String getCollectReceiver();

    @Key("r2_pvi_sender")
    String getPviSender();

    @Key("r2_pvi_receiver")
    String getPviReceiver();

    @Key("r2_fda_bp_snfi_sender")
    String getR2FDANewSender();

    @Key("r2_fda_bp_snfi_receiver")
    String getR2FDANewReceiver();

    @Key("r2_fda_bp_snfi_receiver2")
    String getR2FDANewReceiver2();

    @Key("r3_ema_bp_gsk_sender")
    String getR3EMANewSender();

    @Key("r3_ema_bp_gsk_receiver")
    String getR3EMANewReceiver();

    @Key("r3_ema_bp_gsk_receiver2")
    String getR3EMANewReceiver2();

    @Key("r2_plus_bp_pexel_sender")
    String getR2PlusNewSender();

    @Key("r2_plus_bp_pexel_receiver")
    String getR2PlusNewReceiver();

    @Key("r2_ema_cde_test_sender")
    String getR2EmaNewSender();

    @Key("r2_ema_cde_test_receiver")
    String getR2EmaNewReceiver();

    @Key("r2_pvi_bp_nvrtis_sender")
    String getPviNewSender();

    @Key("r2_pvi_bp_nvrtis_receiver")
    String getPviNewReceiver();

    @Key("r2_fda_source")
    String getR2SourceOfCase();

    @Key("us_global_bu_name")
    String getUsGlobalBuName();

    @Key("it_affiliate_bu_name")
    String getItAffiliateBuName();

    @Key("retry_count")
    String getRetryCount();

    @Key("sandbox_env")
    String getSandbox();

    @Key("EU_GBL_INTAKE_USER1_USERNAME")
    String getEuGlobalUsername1();

    @Key("EU_GBL_INTAKE_USER1_PASSWORD")
    String getEuGlobalUserPassword1();

    @Key("EU_GBL_INTAKE_SUP_USERNAME")
    String getEuGlobalSupervisorUsername();

    @Key("EU_GBL_INTAKE_SUP_PASSWORD")
    String getEuGlobalSupervisorUserPassword();

    @Key("CI_CP_EU_GBL_USERNAME")
    String getCICPEUUsername();

    @Key("CI_CP_EU_GBL_PASSWORD")
    String getCICPEUPassword();

    @Key("CI_CP_US_GBL_USERNAME")
    String getCICPUSUsername();

    @Key("CI_CP_US_GBL_PASSWORD")
    String getCICPUSPassword();

    @Key("JP_GBL_INTAKE_USER_USERNAME")
    String getJpGlobalIntakeUser1Username();

    @Key("JP_GBL_INTAKE_USER_PASSWORD")
    String getJpGlobalIntakeUser1Password();

    @Key("JP_GBL_INTAKE_USER2_USERNAME")
    String getJpGlobalIntakeUser2Username();

    @Key("JP_GBL_INTAKE_USER2_PASSWORD")
    String getJpGlobalIntakeUser2Password();

    @Key("JP_CP_SU_USERNAME")
    String getJpCPSupervisorUserUsername();

    @Key("JP_CP_SU_PASSWORD")
    String getJpCPSupervisorUserPassword();

    @Key("DATA_ENTRY_PDT_USERNAME")
    String getDEPdtUser();

    @Key("DATA_ENTRY_PDT_PASSWORD")
    String getDEPdtPassword();

    @Key("PDT_ACTINIUM_GBL_INTAKE_USER1_USERNAME")
    String getPDTGlobalUsername1();

    @Key("PDT_ACTINIUM_GBL_INTAKE_USER1_PASSWORD")
    String getPDTGlobalPassword();

    @Key("e2b_emdr_box_path")
    String getE2BEMDRBoxPath();

    @Key("emdr_sender")
    String getEmdrSender();

    @Key("emdr_receiver")
    String getEmdrReceiver();

    @Key("e2b_ha_swissmedic_box_path")
    String getHaSwissMedicBoxPath();

    @Key("ha_swissmedic_sender")
    String getHaSwissMedicSender();

    @Key("ha_swissmedic_receiver")
    String getHaSwissMedicReceiver();

    @Key("e2b_bp_canada_box_path")
    String getBpCandaBoxPath();

    @Key("bp_canada_sender")
    String getBpCanadaSender();
    @Key("bp_canada_receiver")
    String getBpCanadaReceiver();

    @Key("e2b_bp_mhra_box_path")
    String getBpMhraBoxPath();

    @Key("bp_mhra_sender")
    String getBpMhraSender();

    @Key("bp_mhra_receiver")
    String getBpMhraReceiver();

    @Key("CIOnly")
    @DefaultValue("false")
    Boolean getCIOnly();

    @Key("PDM_CI_CP_CA_USERNAME")
    String getCICPCanadaUserUsername();

    @Key("PDM_CI_CP_CA_PASSWORD")
    String getCICPCanadaUserPassword();

    @Key("r3_pmda_sender")
    String getR3_pmda_sender();

    @Key("r3_pmda_receiver")
    String getR3_pmda_receiver();

    @Key("e2b_r3_pmda_box_path")
    String getE2b_r3_pmda_box_path();

    @Key("eu_triage_receiver")
    String getEuTriageReceiver();

    @Key("eu_triage_sender")
    String getEuTriageSender();

    @Key("eu_triage_box_path")
    String getEuTriageBoxPath();

    @Key("jp_global_email_box_path")
    String getJpGlobalEmailBoxPath();

    @Key("literature_email")
    String getLiteratureEmail();

    @Key("LITERATURE_USER_USERNAME")
    String getLiteratureUserUsername();

    @Key("LITERATURE_USER_PASSWORD")
    String getLiteratureUserPassword();

}
