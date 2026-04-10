package domain.web.page_objects_unified.pages;

public interface IHospitalizationFullView {
    IHospitalizationFullView verifyStateProvinceNFValue(String value);

    IHospitalizationFullView verifyHospitalizationDurationNFValue(String value);

    IHospitalizationFullView verifyCityNFValue(String value);

    IHospitalizationFullView verifyHospitalNameNFValue(String value);

    IHospitalizationFullView verifyHosName(String HosName);

    IHospitalizationFullView verifyCity(String city);

    IHospitalizationFullView verifyCountry(String country);

    IHospitalizationFullView verifyStateProvince(String State);

    IHospitalizationFullView verifyHospitalizationStartDate(String StartDate);

    IHospitalizationFullView verifyHospitalizationEndDate(String EndDate);

    IHospitalizationFullView verifyHospitalizationOngoing(String Ongoing);

    IHospitalizationFullView verifyHospitalizationDuration(String Duration);

    IHospitalizationFullView verifyHospitalizationunit(String unit);
}
