package domain.web.page_objects_unified.pages;

public interface IHospitalizationFullViewEdit {
    IHospitalizationFullViewEdit clearHospitalName();

    IHospitalizationFullViewEdit enterHospitalName(String hosName);

    IHospitalizationFullViewEdit clearcityName();

    IHospitalizationFullViewEdit entercityName(String city);

    IHospitalizationFullViewEdit clearCountryName();

    IHospitalizationFullViewEdit enterCountryName(String Country);

    IHospitalizationFullViewEdit clearstateName();

    IHospitalizationFullViewEdit enterstateName(String state);

    IHospitalizationFullViewEdit clearhospitalStartDate();

    IHospitalizationFullViewEdit enterhospitalStartDate(String startDate);

    IHospitalizationFullViewEdit clearhospitalEndDate();

    IHospitalizationFullViewEdit enterhospitalEndDate(String endDate);

    IHospitalizationFullViewEdit clearhospitalDuration();

    IHospitalizationFullViewEdit enterhospitalDuration(String Duration);
}
