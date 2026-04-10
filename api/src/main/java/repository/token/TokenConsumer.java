package repository.token;

import data.enums.caseintake.UserType;
import lombok.extern.java.Log;
import repository.RecordRepository;
import salesforce.SalesforceController;

@Log
public class TokenConsumer {
    private static String ADMIN_TOKEN;
    private static String STANDARD_USER_TOKEN;
    private static String CP_USER_TOKEN;
    private static String CP_USER_RO_TOKEN;
    private static String CP_USER_UNBLINDING_TOKEN;
    private static String EU_STANDARD_USER_TOKEN;
    private static String CP_DE_USER_TOKEN;
    private static String CI_CP_EU_GLOBAL_USER_TOKEN;
    private static String CI_CP_US_GLOBAL_USER_TOKEN;
    private static String CP_FR_GLOBAL_USER_TOKEN;

    private static String JP_STANDARD_USER_TOKEN;
    private static String CI_CP_CA_USER_TOKEN;
    private static String US_SUPERVISOR_USER_TOKEN;
    private static String EU_SUPERVISOR_USER_TOKEN;
    private static String LITERATURE_USER_TOKEN;

    private TokenConsumer() {
    }

    private static String logInAsAdmin() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getAdminTokenModel()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsStandardUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getStandardUserTokenModel()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsCPUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCPUserTokenModel()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsCPUserRO() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCPUserROTokenModel()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsCPUserUnblinding() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCPUserUnblindedTokenModel()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsEUStandardUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getEuStandardUserTokenModel()).body()
                   .getBody()
                   .getLoginResponse()
                   .getResult()
                   .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }
    private static String logInAsCPDEUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCPDEUserROTokenModel()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsJPStandardUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getJpStandardUserToken()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsCICPEUGlobalUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCICPEUGlobalUserToken()).body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsCICPUSGlobalUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCICPUSGlobalUserToken())
                    .body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }
    private static String logInAsCPFRGlobalUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCPFRGlobalUserToken())
                    .body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }
    private static String logInAsCanadaUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getCICPCAUserToken())
                    .body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsUsSupervisorUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getUsSupervisorUserToken())
                    .body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsEUSupervisorUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getEuSupervisorUserToken())
                    .body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    private static String logInAsLiteratureSupervisorUser() {
        try {
            return SalesforceController.getSessionId(RecordRepository.getSessionToken().getLiteratureUserToken())
                    .body()
                    .getBody()
                    .getLoginResponse()
                    .getResult()
                    .getSessionId();
        } catch (Exception e) {
            log.info(e.getMessage());
            return null;
        }
    }

    public static String getAccessToken(UserType userType) {
        log.info("_______________TOKEN___________________");
        switch (userType) {
            case ADMIN:
                if (ADMIN_TOKEN == null) {
                    ADMIN_TOKEN = logInAsAdmin();
                }
                log.info(ADMIN_TOKEN);
                return ADMIN_TOKEN;
            case STANDARD_USER:
                if (STANDARD_USER_TOKEN == null) {
                    STANDARD_USER_TOKEN = logInAsStandardUser();
                }
                log.info(STANDARD_USER_TOKEN);
                return STANDARD_USER_TOKEN;
            case CP_USER:
                if (CP_USER_TOKEN == null) {
                    CP_USER_TOKEN = logInAsCPUser();
                }
                log.info(CP_USER_TOKEN);
                return CP_USER_TOKEN;
            case CP_USER_RO:
                if (CP_USER_RO_TOKEN == null) {
                    CP_USER_RO_TOKEN = logInAsCPUserRO();
                }
                log.info(CP_USER_RO_TOKEN);
                return CP_USER_RO_TOKEN;
            case CP_UNBLINDING:
                if (CP_USER_UNBLINDING_TOKEN == null) {
                    CP_USER_UNBLINDING_TOKEN = logInAsCPUserUnblinding();
                }
                log.info(CP_USER_UNBLINDING_TOKEN);
                return CP_USER_UNBLINDING_TOKEN;
            case EU_STANDARD_USER:
                if (EU_STANDARD_USER_TOKEN == null) {
                    EU_STANDARD_USER_TOKEN = logInAsEUStandardUser();
                }
                log.info(EU_STANDARD_USER_TOKEN);
                return EU_STANDARD_USER_TOKEN;
            case CP_DE_USER:
                if (CP_DE_USER_TOKEN == null) {
                    CP_DE_USER_TOKEN = logInAsCPDEUser();
                }
                log.info(CP_DE_USER_TOKEN);
                return CP_DE_USER_TOKEN;
            case JP_USER:
                if (JP_STANDARD_USER_TOKEN == null) {
                    JP_STANDARD_USER_TOKEN = logInAsJPStandardUser();
                }
                log.info(JP_STANDARD_USER_TOKEN);
                return JP_STANDARD_USER_TOKEN;
            case CI_CP_EU_GLOBAL:
                if (CI_CP_EU_GLOBAL_USER_TOKEN == null) {
                    CI_CP_EU_GLOBAL_USER_TOKEN = logInAsCICPEUGlobalUser();
                }
                log.info(CI_CP_EU_GLOBAL_USER_TOKEN);
                return CI_CP_EU_GLOBAL_USER_TOKEN;
            case CI_CP_US_GLOBAL:
                if (CI_CP_US_GLOBAL_USER_TOKEN == null) {
                    CI_CP_US_GLOBAL_USER_TOKEN = logInAsCICPUSGlobalUser();
                }
                log.info(CI_CP_US_GLOBAL_USER_TOKEN);
                return CI_CP_US_GLOBAL_USER_TOKEN;
            case CP_FR_GLOBAL:
                if (CP_FR_GLOBAL_USER_TOKEN == null) {
                    CP_FR_GLOBAL_USER_TOKEN = logInAsCPFRGlobalUser();
                }
                log.info(CP_FR_GLOBAL_USER_TOKEN);
                return CP_FR_GLOBAL_USER_TOKEN;
            case CI_CP_CA_USER:
                if (CI_CP_CA_USER_TOKEN == null) {
                    CI_CP_CA_USER_TOKEN = logInAsCanadaUser();
                }
                log.info(CI_CP_CA_USER_TOKEN);
                return CI_CP_CA_USER_TOKEN;
            case US_SUPERVISOR_USER:
                if (US_SUPERVISOR_USER_TOKEN == null) {
                    US_SUPERVISOR_USER_TOKEN = logInAsUsSupervisorUser();
                }
                log.info(US_SUPERVISOR_USER_TOKEN);
                return US_SUPERVISOR_USER_TOKEN;
            case EU_SUPERVISOR_USER:
                if (EU_SUPERVISOR_USER_TOKEN == null) {
                    EU_SUPERVISOR_USER_TOKEN = logInAsEUSupervisorUser();
                }
                log.info(EU_SUPERVISOR_USER_TOKEN);
                return EU_SUPERVISOR_USER_TOKEN;
            case LITERATURE_USER:
                if (LITERATURE_USER_TOKEN == null) {
                    LITERATURE_USER_TOKEN = logInAsLiteratureSupervisorUser();
                }
                log.info(LITERATURE_USER_TOKEN);
                return LITERATURE_USER_TOKEN;
            default:
                throw new IllegalArgumentException("There is no token for " + userType.name());
        }
    }
}