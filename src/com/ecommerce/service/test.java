package com.ecommerce.service;

import com.adventnet.db.api.RelationalAPI;
import com.adventnet.ds.query.*;
import com.adventnet.meagentframework.METENANTDETAILS;

public class test {
    public static void main(String[] args) throws QueryConstructionException {
        Criteria tenantCrit = new Criteria(Column.getColumn(METENANTDETAILS.TABLE,METENANTDETAILS.TENANT_UUID),"sddsds", QueryConstants.EQUAL);
        SelectQuery meTenantDetailsSelectQuery = new SelectQueryImpl(Table.getTable(METENANTDETAILS.TABLE));
        meTenantDetailsSelectQuery.addSelectColumn(new Column(null, "*"));
        meTenantDetailsSelectQuery.setCriteria(tenantCrit);

        String sqlStr = RelationalAPI.getInstance().getSelectSQL(meTenantDetailsSelectQuery);
        System.out.println("Test class in ecommerce service package");
    }
}
