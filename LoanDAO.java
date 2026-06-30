package com.mfi.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mfi.bean.Loan;

import com.mfi.util.DBUtil;

public class LoanDAO {

    public boolean createLoan(Loan loan) {

        try {

            Connection con =
                    DBUtil.getDBConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery( "SELECT 'LN' || LOAN_SEQ.NEXTVAL FROM DUAL");

            if(rs.next()) {loan.setLoanID(rs.getString(1));
            }

            String sql ="INSERT INTO LOAN_TBL VALUES(?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =con.prepareStatement(sql);

            ps.setString(1, loan.getLoanID());
            ps.setString(2, loan.getBorrowerID());
            ps.setString(3, loan.getProductName());
            ps.setBigDecimal(4, loan.getPrincipalAmount());
            ps.setBigDecimal(5, loan.getAnnualInterestRate());
            ps.setInt(6, loan.getTermMonths());
            ps.setString(7, loan.getRepaymentFrequency());
            ps.setDate(8, loan.getDisbursementDate());
            ps.setBigDecimal(9, loan.getOutstandingPrincipal());
            ps.setString(10, loan.getStatus());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public Loan findLoan(String loanID) {

        Loan loan = null;

        try {

            Connection con = DBUtil.getDBConnection();

            String sql = "SELECT * FROM LOAN_TBL WHERE LOAN_ID=?";

            PreparedStatement ps =con.prepareStatement(sql);

            ps.setString(1, loanID);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                loan = new Loan();

                loan.setLoanID(rs.getString(1));
                loan.setBorrowerID(rs.getString(2));
                loan.setProductName(rs.getString(3));
                loan.setPrincipalAmount(rs.getBigDecimal(4));
                loan.setAnnualInterestRate(rs.getBigDecimal(5));
                loan.setTermMonths(rs.getInt(6));
                loan.setRepaymentFrequency(rs.getString(7));
                loan.setDisbursementDate(rs.getDate(8));
                loan.setOutstandingPrincipal(rs.getBigDecimal(9));
                loan.setStatus(rs.getString(10));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return loan;
    }
    
}