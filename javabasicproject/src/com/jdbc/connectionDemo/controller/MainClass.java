
package com.jdbc.connectionDemo.controller;

import com.jdbc.connectionDemo.da.JDBCExample;
import com.jdbc.connectionDemo.model.Student;

public class MainClass {

    public static void main(String[] args) {

        JDBCExample db = new JDBCExample();

        Student s = new Student();

        s.setStno(6);
        s.setStname("govindh");
        s.setMarks(100);

        // Insert student record
        // db.insert(s);

        // Retrieve student records
        // db.selectData();

        // Call stored procedure
        db.callProcedure();

    }
}
