/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package DAO;

import java.util.List;

/**
 *
 * @author faxin
 */
public interface CrudDAO<Generical> {
    void create(Generical g);
    Generical read(int id);
    List<Generical> readAll();
    void update(Generical g);
    void delete(int id);
}
