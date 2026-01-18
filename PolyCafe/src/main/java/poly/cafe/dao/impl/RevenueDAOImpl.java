/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.util.Date;
import java.util.List;
import poly.cafe.dao.RevenueDAO;
import poly.cafe.entity.Revenue;
import poly.cafe.entity.Revenue.ByCategory;
import poly.cafe.entity.Revenue.ByUser;
import poly.cafe.util.XQuery;

/**
 *
 * @author ADMIN
 */
public class RevenueDAOImpl implements RevenueDAO {

    @Override
    public List<ByCategory> getByCategory(Date begin, Date end) {
        String revenueByCategorySql
                = "SELECT category.Name AS category, " // chữ thường
                + " sum(detail.UnitPrice*detail.Quantity*(1-detail.Discount)) AS revenue,"
                + " sum(detail.Quantity) AS quantity,"
                + " min(detail.UnitPrice) AS minPrice,"
                + " max(detail.UnitPrice) AS maxPrice,"
                + " avg(detail.UnitPrice) AS avgPrice "
                + "FROM BillDetails detail "
                + " JOIN Drinks drink ON drink.Id=detail.DrinkId"
                + " JOIN Categories category ON category.Id=drink.CategoryId"
                + " JOIN Bills bill ON bill.Id=detail.BillId "
                + "WHERE bill.Status=1 "
                + " AND bill.Checkout IS NOT NULL "
                + " AND bill.Checkout BETWEEN ? AND ? "
                + "GROUP BY category.Name "
                + "ORDER BY quantity DESC";
        return XQuery.getBeanList(ByCategory.class, revenueByCategorySql, begin, end);
    }

    @Override
    public List<ByUser> getByUser(Date begin, Date end) {
        String revenueByUserSql
                = "SELECT bill.Username AS [user], " // chữ thường
                + " sum(detail.UnitPrice*detail.Quantity*(1-detail.Discount)) AS revenue,"
                + " count(DISTINCT detail.BillId) AS quantity,"
                + " min(bill.Checkin) AS firstTime,"
                + " max(bill.Checkin) AS lastTime "
                + "FROM BillDetails detail "
                + " JOIN Bills bill ON bill.Id=detail.BillId "
                + "WHERE bill.Status=1 "
                + " AND bill.Checkout IS NOT NULL "
                + " AND bill.Checkout BETWEEN ? AND ? "
                + "GROUP BY bill.Username "
                + "ORDER BY quantity DESC";
        return XQuery.getBeanList(ByUser.class, revenueByUserSql, begin, end);
    }

}
