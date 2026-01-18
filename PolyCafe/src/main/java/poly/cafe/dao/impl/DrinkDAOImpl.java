/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import poly.cafe.dao.DrinkDAO;
import poly.cafe.entity.Drink;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

/**
 *
 * @author ADMIN
 */
public class DrinkDAOImpl implements DrinkDAO {

    String createSql = "INSERT INTO Drinks(Id, Name, UnitPrice, Discount, Image, Available, CategoryId) VALUES (?, ?, ?, ?, ?, ?, ?)";
    String updateSql = "UPDATE Drinks SET Name=?, UnitPrice=?, Discount=?, Image=?, Available=?, CategoryId=? WHERE Id=?";
    String deleteSql = "DELETE FROM Drinks WHERE Id=?";
    String findAllSql = "SELECT d.*, c.Name AS CategoryName "
            + "FROM Drinks d "
            + "JOIN Categories c ON d.CategoryId = c.Id";
    String findByIdSql = "SELECT d.*, c.Name AS CategoryName "
            + "FROM Drinks d "
            + "JOIN Categories c ON d.CategoryId = c.Id "
            + "WHERE d.Id=?";
    String findByCategoryIdSql = "SELECT d.*, c.Name AS CategoryName\n"
            + "FROM Drinks d\n"
            + "JOIN Categories c ON d.CategoryId = c.Id\n"
            + "WHERE d.CategoryId = ?";

    @Override
    public List<Drink> findByCategoryId(String categoryId) {
        List<Drink> list = new ArrayList<>();
        String sql = "SELECT d.*, c.Name AS CategoryName "
                + "FROM Drinks d "
                + "JOIN Categories c ON d.CategoryId = c.Id "
                + "WHERE d.CategoryId = ?";
        try (
                Connection con = XJdbc.openConnection(); PreparedStatement ps = con.prepareStatement(sql);) {
            ps.setString(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Drink drink = new Drink();
                drink.setId(rs.getString("Id"));
                drink.setName(rs.getString("Name"));
                drink.setUnitPrice(rs.getFloat("UnitPrice"));
                drink.setDiscount(rs.getFloat("Discount"));
                drink.setImage(rs.getString("Image"));
                drink.setAvailable(rs.getBoolean("Available"));
                drink.setCategoryId(rs.getString("CategoryId"));
                drink.setCategoryName(rs.getString("CategoryName"));
                list.add(drink);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Drink create(Drink entity) {
        Object[] values = {
            entity.getId(),
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getImage(),
            entity.isAvailable(),
            entity.getCategoryId()
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    @Override
    public void update(Drink entity) {
        Object[] values = {
            entity.getName(),
            entity.getUnitPrice(),
            entity.getDiscount(),
            entity.getImage(),
            entity.isAvailable(),
            entity.getCategoryId(),
            entity.getId()
        };
        XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<Drink> findAll() {
        return XQuery.getBeanList(Drink.class, findAllSql);
    }

    @Override
    public Drink findById(String id) {
        return XQuery.getSingleBean(Drink.class, findByIdSql, id);
    }

}
