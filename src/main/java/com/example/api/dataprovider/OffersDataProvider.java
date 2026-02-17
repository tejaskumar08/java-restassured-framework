
package com.example.api.dataprovider;

import com.example.api.common.CommonUtils;
import org.testng.annotations.DataProvider;

import java.util.List;

public class OffersDataProvider {
    @DataProvider(name = "offersCsv")
    public Object[][] offersCsv() {
        List<String[]> rows = CommonUtils.readCsvLines("csv/offers.csv");
        Object[][] data = new Object[rows.size()][];
        for (int i = 0; i < rows.size(); i++) {
            data[i] = rows.get(i);
        }
        return data;
    }
}
