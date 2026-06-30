package com.mfi.app;
import java.math.BigDecimal;
import java.sql.Date;
import com.mfi.bean.Borrower;
import com.mfi.bean.Loan;
import com.mfi.service.MfiService;

public class MfiMain {
 public static void main(String[] args) {

        MfiService service = new MfiService();
        Borrower b = new Borrower();

        b.setFullName("HARI");
        b.setGender("MALE");
        b.setDateOfBirth(Date.valueOf("2006-05-24"));
        b.setPrimaryPhone("6380872055");
        b.setVillageOrArea("Sunrise Colony");
        b.setRiskCategory("LOW");
        b.setStatus("ACTIVE");

        boolean result = service.registerNewBorrower(b);

        if(result)
            System.out.println("Borrower Added Successfully");
        else
            System.out.println("Borrower Not Added");

       Borrower borrower =service.viewBorrowerDetails("BR3001");

        if(borrower != null) {

            System.out.println("\nBorrower Details");

            System.out.println("Borrower ID : " + borrower.getBorrowerID());

            System.out.println("Name : "+ borrower.getFullName());

            System.out.println("Phone : "+ borrower.getPrimaryPhone());

            System.out.println("Risk Category : "+ borrower.getRiskCategory());

            System.out.println("Status : " + borrower.getStatus());
        }
        System.out.println("\nAll Borrowers");
        service.displayAllBorrowers();

       

        Loan loan = new Loan();
       
        loan.setBorrowerID("BR3001");

        loan.setProductName("Women Group Loan");

        loan.setPrincipalAmount(new BigDecimal("50000"));

        loan.setAnnualInterestRate(new BigDecimal("18"));

        loan.setTermMonths(12);

        loan.setRepaymentFrequency("MONTHLY");

        loan.setDisbursementDate(Date.valueOf("2025-01-15"));

        loan.setOutstandingPrincipal(new BigDecimal("50000"));

        loan.setStatus("ACTIVE");

        boolean loanResult =service.createLoanAccount(loan);

        if(loanResult)
            System.out.println("\nLoan Created Successfully");
        else
            System.out.println( "\nLoan Creation Failed");

       Loan foundLoan = service.viewLoanDetails("LN3002");

        if(foundLoan != null) {

            System.out.println("\nLoan Details");

            System.out.println("Loan ID : "+ foundLoan.getLoanID());

            System.out.println("Borrower ID : " + foundLoan.getBorrowerID());

            System.out.println("Product : " + foundLoan.getProductName());

            System.out.println("Amount : "+ foundLoan.getPrincipalAmount());

            System.out.println("Status : " + foundLoan.getStatus());

        } else {
        	System.out.println("Loan Not Found");
        }
    }
}