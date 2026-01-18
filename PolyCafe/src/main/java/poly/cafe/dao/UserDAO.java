/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
// định nghĩa các phương thức thao tác dữ liệu với người dùng 
package poly.cafe.dao;

import poly.cafe.entity.User;

public interface UserDAO extends CrudDAO<User, String>{
    User findById(String username);
}
