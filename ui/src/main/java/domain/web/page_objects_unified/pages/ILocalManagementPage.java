package domain.web.page_objects_unified.pages;


import java.util.List;

public interface ILocalManagementPage {
    ILocalPacketView clickLocalPackageInGrid(String gridName, String cellText);

    ILocalPacketView verifyLocalPackageColumns(String gridName, List<String> listOfColumns);

    ILocalPacketView verifyCSRLocalID(String gridName, String uniqueValue, String csrId);

    ILocalPacketView verifyCountry(String gridName, String uniqueValues, String countryName);

    ILocalPacketView verifyStatus(String gridName, String uniqueValues, String status);

    ILocalPacketView verifyOwner(String gridName, String uniqueValues, String owner);

}
