package data.enums;

import data.SystemProperties;
import lombok.extern.java.Log;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Log
public enum AppUser {

    CASE_INTAKE_US_SUPERVISOR {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_SUP_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO31_INT_US_Global_Intake_Supervisor_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_SUP_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO31_INT_US_Global_Intake_Supervisor_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_SUP_NAME");
            } else {
                return SystemProperties.getValue("AUTO31_INT_US_Global_Intake_Supervisor_NAME");
            }
        }
    },

    CASE_PROCESSING_SUPERVISOR {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_CP_SUPR_USER_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO28_US_CP_Supervisor_User_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_CP_SUPR_USER_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO28_US_CP_Supervisor_User_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_CP_SUPR_USER_NAME");
            } else {
                return SystemProperties.getValue("AUTO28_US_CP_Supervisor_User_NAME");
            }
        }
    },

    CASE_INTAKE_EU_SUPERVISOR {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("EU_GBL_INTAKE_SUP_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("EU_GBL_INTAKE_SUP_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("EU_GBL_INTAKE_SUP_NAME");
        }
    },
    US_SPONSOR_OVERSIGHT {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("US_SPONSOR_OVERSIGHT_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("US_SPONSOR_OVERSIGHT_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("US_SPONSOR_OVERSIGHT_NAME");
        }
    },
    CASE_INTAKE_EU_USER1 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("EU_GBL_INTAKE_USER1_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("EU_GBL_INTAKE_USER1_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("EU_GBL_INTAKE_USER1_NAME");
        }
    },
    CI_CP_EU_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("CI_CP_EU_GBL_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("CI_CP_EU_GBL_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("CI_CP_EU_GBL_NAME");
        }
    },
    ALL_BU_FULL_IVP_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("ALL_BU_FULL_IVP_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("ALL_BU_FULL_IVP_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("ALL_BU_FULL_IVP_NAME");
        }
    },

    US_GLOBAL_INTAKE_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_NAME");
            }
        }
    },

    US_GLOBAL_INTAKE_USER_2 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_USER2_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_USER2_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_USER2_NAME");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_NAME");
            }
        }
    },

    GLOBAL_INTAKE_READ_ONLY_USER {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_READ_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_READ_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_GBL_INTAKE_READ_NAME");
            } else {
                return SystemProperties.getValue("AUTO23_US_Global_Intake_User_2_NAME");
            }
        }
    },

    DATA_ENTRY_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_DATA_ENTRY_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_DATA_ENTRY_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_DATA_ENTRY_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_NAME");
            }
        }
    },

    DATA_ENTRY_USER_2 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_DATA_ENTRY_USER2_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_DATA_ENTRY_USER2_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_DATA_ENTRY_USER2_NAME");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_NAME");
            }
        }
    },

    US_CP_READ_ONLY_USER {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_CP_READ_ONLY_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_CP_READ_ONLY_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_CP_READ_ONLY_NAME");
            } else {
                return SystemProperties.getValue("AUTO24_US_Data_Entry_User_1_NAME");
            }
        }
    },

    DATA_LOADER_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("DATA_LOADER_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO30_Data_Loader_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("DATA_LOADER_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO30_Data_Loader_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("DATA_LOADER_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO30_Data_Loader_User_1_NAME");
            }
        }
    },

    MEDICAL_REVIEW_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_MED_REVIEW_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO25_US_Med_Review_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_MED_REVIEW_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO25_US_Med_Review_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_MED_REVIEW_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO25_US_Med_Review_User_1_NAME");
            }
        }
    },
    MEDICAL_REVIEW_USER_2 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("US_MED_REVIEW_USER2_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("US_MED_REVIEW_USER2_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("US_MED_REVIEW_USER2_NAME");
        }
    },
    FINALIZATION_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_FINALIZATION_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO26_US_Finalization_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_FINALIZATION_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO26_US_Finalization_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_FINALIZATION_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO26_US_Finalization_User_1_NAME");
            }
        }
    },
    FINALIZATION_USER_2 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("US_FINALIZATION_USER2_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("US_FINALIZATION_USER2_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("US_FINALIZATION_USER2_NAME");
        }
    },

    SUBMISSION_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("US_SUBMISSION_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO27_US_Submission_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("US_SUBMISSION_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO27_US_Submission_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("US_SUBMISSION_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO27_US_Submission_User_1_NAME");
            }
        }
    },

    SUBMISSION_USER_2 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("US_SUBMISSION_USER2_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("US_SUBMISSION_USER2_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("US_SUBMISSION_USER2_NAME");
        }
    },

    BUSINESS_ADMIN_USER_1 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("BUSINESS_ADMIN_USER1_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO29_Business_Admin_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("BUSINESS_ADMIN_USER1_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO29_Business_Admin_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("BUSINESS_ADMIN_USER1_NAME");
            } else {
                return SystemProperties.getValue("AUTO29_Business_Admin_User_1_NAME");
            }
        }
    },

    BUSINESS_ADMIN_USER_2 {
        @Override
        public String getUsername() {
            if (defaultUser) {
                return SystemProperties.getValue("BUSINESS_ADMIN_USER2_USERNAME");
            } else {
                return SystemProperties.getValue("AUTO29_Business_Admin_User_1_USERNAME");
            }
        }

        @Override
        public String getPassword() {
            if (defaultUser) {
                return SystemProperties.getValue("BUSINESS_ADMIN_USER2_PASSWORD");
            } else {
                return SystemProperties.getValue("AUTO29_Business_Admin_User_1_PASSWORD");
            }
        }

        @Override
        public String getName() {
            if (defaultUser) {
                return SystemProperties.getValue("BUSINESS_ADMIN_USER2_NAME");
            } else {
                return SystemProperties.getValue("AUTO29_Business_Admin_User_1_NAME");
            }
        }
    },

    CASE_PROCESSING_JAPAN_SUPERVISOR {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("JP_CP_SU_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("JP_CP_SU_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("JP_CP_SU_NAME");
        }
    },
    CASE_INTAKE_JAPAN_SUPERVISOR {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("AUTO85_JP_GLOBAL_INTAKE_SUPERVISOR_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("AUTO85_JP_GLOBAL_INTAKE_SUPERVISOR_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("AUTO85_JP_GLOBAL_INTAKE_SUPERVISOR_NAME");
        }
    },
    GLOBAL_INTAKE_JAPAN_USER_1 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("JP_GBL_INTAKE_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("JP_GBL_INTAKE_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("JP_GBL_INTAKE_USER_NAME");
        }
    },
    PDT_GLOBAL_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("PDT_ACTINIUM_GBL_INTAKE_USER1_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("PDT_ACTINIUM_GBL_INTAKE_USER1_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("PDT_ACTINIUM_GBL_INTAKE_USER1_NAME");
        }
    },

    CP_AUTOMATION_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("CP_AUTOMATION_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("CP_AUTOMATION_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("CP_AUTOMATION_USER_NAME");
        }
    },
    DATA_ENTRY_PDT {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("DATA_ENTRY_PDT_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("DATA_ENTRY_PDT_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("DATA_ENTRY_PDT_NAME");
        }
    },
    FR_CP_SUPR_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("FR_CP_SUPR_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("FR_CP_SUPR_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("FR_CP_SUPR_USER_NAME");
        }
    },
    DE_CP_SUPR_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("DE_CP_SUPR_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("DE_CP_SUPR_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("DE_CP_SUPR_USER_NAME");
        }
    },
    PDM_CI_CP_CA_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("PDM_CI_CP_CA_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("PDM_CI_CP_CA_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("PDM_CI_CP_CA_NAME");
        }
    },
    CI_CP_EU_GBL_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("CI_CP_EU_GBL_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("CI_CP_EU_GBL_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("CI_CP_EU_GBL_NAME");
        }
    },
    IT_AFFILIATE_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("it_affiliate_user1");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("it_affiliate_user1_password");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("it_affiliate_user1_name");
        }
    },
    MULTI_BU_GEN_EU_GBL_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("MULTIBU_CI_GEN_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("MULTIBU_CI_GEN_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("MULTIBU_CI_GEN_USER_NAME");
        }
    },
    MULTIBU_CI_SUPER_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("MULTIBU_CI_SUPER_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("MULTIBU_CI_SUPER_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("MULTIBU_CI_SUPER_USER_NAME");
        }
    },

    SYSTEM_ADMIN_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("SYSTEM_ADMIN_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("SYSTEM_ADMIN_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return null;
        }
    },

    MULTIBU_CP_SUPER_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("MULTIBU_CP_SUPER_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("MULTIBU_CP_SUPER_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("MULTIBU_CP_SUPER_USER_NAME");
        }
    },
    LITERATURE_USER {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("LITERATURE_USER_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("LITERATURE_USER_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("MULTIBU_CI_SUPER_USER_NAME");
        }
    },

    SAFETY_REVIEW_USER_1 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("SAFETY_REVIEW_CI_USER_1_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("SAFETY_REVIEW_CI_USER_1_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("SAFETY_REVIEW_CI_USER_1_NAME");
        }
    },

    CASE_INTAKE_EU_USER2 {
        @Override
        public String getUsername() {
            return SystemProperties.getValue("EU_GBL_INTAKE_USER2_USERNAME");
        }

        @Override
        public String getPassword() {
            return SystemProperties.getValue("EU_GBL_INTAKE_USER2_PASSWORD");
        }

        @Override
        public String getName() {
            return SystemProperties.getValue("EU_GBL_INTAKE_USER2_NAME");
        }
    };

    private static final boolean isSmoke = SystemProperties.SUITE_NAME.toLowerCase().contains("smoke");
    private static final boolean defaultUser = SystemProperties.DEFAULT_USER.toLowerCase().contains("true");


    public abstract String getUsername();

    public abstract String getPassword();

    public abstract String getName();
    public static Map<String, String> getAllUsernamesAndPasswords() {
        Map<String, String> users = new HashMap<>();
        for (AppUser appUser : AppUser.values()) {
            if (!Objects.nonNull(appUser.getUsername()) || appUser.getUsername().isEmpty()) {
                log.warning("Username is null for user: " + appUser);
                continue;
            }
            users.put(appUser.getUsername(), appUser.getPassword());
        }
        return users;
    }
}