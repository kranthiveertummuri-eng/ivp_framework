package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRAssessmentFields implements SObjectFields {
    NARRATIVE_TEXT_EN(NAMESPACE_CORE + "__Narrative_Text_EN__c", "Case Narrative"),
    CSR(NAMESPACE_CORE + "__CSR__c", "Case"),
    ID("Id", "Id"),
    REPORTER_COMMENTS_EN(NAMESPACE_CORE + "__Reporter_Comment_EN__c", "Reporter Comments"),
    SENDER_COMMENTS_EN(NAMESPACE_CORE + "__License_Partner_Comment_EN__c", "Sender Comments"),
    COMPANY_COMMENTS_EN(NAMESPACE_CORE + "__Company_Comment_EN__c", "Company Comments"),
    ANALYSIS_OF_SIMILAR_EVENTS_EN(NAMESPACE_CORE + "__Evaluation_Comment_EN__c", "Analysis of Similar Events"),
    NARRATIVE_SUPPLEMENT_EN(NAMESPACE_CORE + "__Narrative_Supplement_EN__c", "Narrative Supplement"),
    REPORTER_COMMENTS_JA(NAMESPACE_CORE + "__Reporter_Comment_JA__c", "Reporter Comments"),
    SENDER_COMMENTS_JA(NAMESPACE_CORE + "__License_Partner_Comment_JA__c", "Sender Comments"),
    COMPANY_COMMENTS_JA(NAMESPACE_CORE + "__Company_Comment_JA__c", "Company Comments"),
    ANALYSIS_OF_SIMILAR_EVENTS_JA(NAMESPACE_CORE + "__Evaluation_Comment_JA__c", "Analysis of Similar Events"),
    NARRATIVE_SUPPLEMENT_JA(NAMESPACE_CORE + "__Narrative_Supplement_JA__c", "Narrative Supplement"),
    NARRATIVE_TEXT_JA(NAMESPACE_CORE + "__Narrative_Text_JA__c", "Case Narrative");

    public static final String CSR_ASSESSMENT_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Assessment__c";
    private final String name;
    private final String label;

    CSRAssessmentFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getLabel() {
        return label;
    }

}

