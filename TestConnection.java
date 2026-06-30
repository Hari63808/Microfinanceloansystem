package com.mfi.app;

import java.sql.Connection;
import com.mfi.util.DBUtil;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBUtil.getDBConnection();

        if(con != null)
            System.out.println("Database Connected Successfully");
        else
            System.out.println("Connection Failed");
    }
}