/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.session;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import za.ac.tut.model.Employee;

/**
 *
 * @author Sifiso
 */
@Stateless
public class EmployeeBean implements EmployeeService{
    @PersistenceContext(unitName = "EmployeeJEE-ejbPU")
    EntityManager em ;
    @Override
    public void addEmployee(Employee emp) {
       em.persist(emp);
    }
    
}
