package db.queries.objects;

import com.jayway.jsonpath.JsonPath;
import db.snowflake.SnowFlakeDBConnection;
import data.models.caseintake.ProductComponentModel;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static db.queries.objects.ProductColumns.*;

public class ProductQueries {


    public static ProductComponentModel getProductWithConstituentsByCountry(String country) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_PRODUCT_HIERARCHY \n" +
                "WHERE " + CONSTITUENTS + " is not null\n" +
                "AND " + COUNTRY_EN + " = '" + country + "'\n" +
                "ORDER BY " + PRODUCT_CODE + " LIMIT 1;";

        try {
            Statement statement = SnowFlakeDBConnection.getSnowflakeConnection().createStatement();
            ResultSet rs = statement.executeQuery(query);
            rs.next();

            return ProductComponentModel.builder()
                    .approvalName(rs.getString(APPROVAL_NAME.name()))
                    .productName(rs.getString(PRODUCT_NAME_EN.name()))
                    .productVariationCode(rs.getString(PRODUCT_VARIATION_CODE.name()))
                    .productCode(rs.getString(PRODUCT_CODE.name()))
                    .licenseCodeType(rs.getString(LICENSE_CODE_TYPE_EN.name()))
                    .licenseCountry(rs.getString(COUNTRY_EN.name()))
                    .licenseName(rs.getString(LICENSE_NAME.name()))
                    .licenseNumber(rs.getString(LICENSE_NUMBER.name()))
                    .genericName(rs.getString(GENERIC_NAME_EN.name()))
                    .manufacturer(rs.getString(MANUFACTURER_EN.name()))
                    .formulation(rs.getString(FORMULATION_EN.name()))
                    .licenseType(rs.getString(LICENSE_TYPE_EN.name()))
                    .constituents(JsonPath.parse(rs.getString(CONSTITUENTS.name())).read("$..part_name_en"))
                    .build();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static int getActiveProductCountForApprovalNameAndCountry(String approvalName, String country) {
        String query = "SELECT COUNT(*) as COUNT \n" +
                "FROM REF.REF_PRODUCT_HIERARCHY \n" +
                "WHERE " + APPROVAL_NAME + " = '" + approvalName + "'\n" +
                "AND " + COUNTRY_EN + " = '" + country + "'\n" +
                "AND " + WITHDRAWN_LICENSE + " = false \n" +
                "AND " + LICENSE_INACTIVE_DATE + " is null";

        try {
            Statement statement = SnowFlakeDBConnection.getSnowflakeConnection().createStatement();
            ResultSet rs = statement.executeQuery(query);
            rs.next();
            return rs.getInt("COUNT");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static int getActiveProductCountForApprovalName(String approvalName) {
        String query = "SELECT COUNT(*) as COUNT \n" +
                "FROM REF.REF_PRODUCT_HIERARCHY \n" +
                "WHERE " + APPROVAL_NAME + " = '" + approvalName + "'\n" +
                "AND " + WITHDRAWN_LICENSE + " = false \n" +
                "AND " + LICENSE_INACTIVE_DATE + " is null";

        try {
            Statement statement = SnowFlakeDBConnection.getSnowflakeConnection().createStatement();
            ResultSet rs = statement.executeQuery(query);
            rs.next();
            return rs.getInt("COUNT");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static ProductComponentModel getActiveLicenseWithEarliestActiveDateAndMinSortOrderByApprovalNameAndCountryRegion(String approvalName, String countryRegion) {
        String query = "SELECT * " +
                "FROM REF.VW_REF_PRODUCT_HIERARCHY \n" +
                "WHERE " + APPROVAL_NAME + " = '" + approvalName + "'\n" +
                "AND " + COUNTRY_REGION_RESULTS_EN + " = '" + countryRegion + "'\n" +
                "AND " + WITHDRAWN_LICENSE + " = false \n" +
                "AND " + LICENSE_INACTIVE_DATE + " is null \n" +
                "order by " + LICENSE_ACTIVE_DATE + " , " + LICENSE_SORT_ORDER + " asc LIMIT 1";

        try {
            Statement statement = SnowFlakeDBConnection.getSnowflakeConnection().createStatement();
            ResultSet rs = statement.executeQuery(query);
            rs.next();

            return ProductComponentModel.builder()
                    .approvalName(rs.getString(APPROVAL_NAME.name()))
                    .licenseCountryRegion(rs.getString(COUNTRY_REGION_RESULTS_EN.name()))
                    .licenseName(rs.getString(LICENSE_NAME.name()))
                    .licenseNumber(rs.getString(LICENSE_NUMBER.name()))
                    .licenseCodeType(rs.getString(LICENSE_CODE_TYPE_EN.name()))
                    .licenseType(rs.getString(LICENSE_PRODUCT_TYPE_EN.name()))
                    .build();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
