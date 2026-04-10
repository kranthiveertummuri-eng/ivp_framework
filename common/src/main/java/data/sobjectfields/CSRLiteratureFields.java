package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRLiteratureFields implements SObjectFields {
    AUTHOR_NAME(NAMESPACE_CORE + "__Author_Name__c", "Author"),
    CSR(NAMESPACE_CORE + "__CSR__c", "Case"),
    DIGITAL_OBJECT_IDENTIFIER(NAMESPACE_CORE + "__Digital_Object_Identifier__c", "Digital Object Identifier"),
    ID("Id", "Id"),
    JOURNAL_NAME(NAMESPACE_CORE + "__Journal_Name__c", "Journal"),
    PAGES(NAMESPACE_CORE + "__Pages__c", "Pages"),
    PUBLISH_COUNTRY_ID(NAMESPACE_CORE + "__Publish_Country__c", "Country of Publication"),
    RESEARCH_CLASSIFICATION_ID(NAMESPACE_CORE + "__Research_Classification__c", "Test / Research Classification"),
    LITERATURE_TITLE(NAMESPACE_CORE + "__Literature_Title__c", "Literature Title"),
    VOLUME(NAMESPACE_CORE + "__Volume__c", "Volume"),
    PUBLISH_YEAR(NAMESPACE_CORE + "__Published_Year__c", "YEAR");

    public static final String CSR_LITERATURE_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Literature__c";
    private final String name;
    private final String label;

    CSRLiteratureFields(String name, String label) {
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

