package domain.web.page_objects_unified.pages;


public interface IProductHistoryFullViewEdit {


    IProductHistoryFullViewEdit selectStartDateNFValue(String nfValue);

    IProductHistoryFullViewEdit setStartDate(String startDateValue);

    IProductHistoryFullViewEdit selectEndDateNFValue(String nfValue);

    IProductHistoryFullViewEdit setEndDate(String endDateValue);

    IProductHistoryFullViewEdit checkEndDateFieldDisabled();

    IProductHistoryFullViewEdit selectContinuing(String continuingValue);

    IProductHistoryFullViewEdit selectProductNameAsReportedNFValue(String nfValue);

    IProductHistoryFullViewEdit setProductNameAsReported(String prodNameRepoValue);

    IProductHistoryFullViewEdit checkProductNameFieldDisabled();

    IProductHistoryFullViewEdit checkGenericNameFieldDisabled();

    IProductHistoryFullViewEdit setIndicationAsReported(String condAsRepoValue);

    IProductHistoryFullViewEdit checkIndicationMedDRALLTFieldDisabled();

    IProductHistoryFullViewEdit checkIndicationMedDRAPTFieldDisabled();

    IProductHistoryFullViewEdit setReactionAsReported(String reactAsRepoValue);

    IProductHistoryFullViewEdit checkReactionMedDRALLTFieldDisabled();

    IProductHistoryFullViewEdit checkReactionMedDRAPTFieldDisabled();

    IProductHistoryFullViewEdit setComments(String commentValue);


}
