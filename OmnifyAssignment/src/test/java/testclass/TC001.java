package testclass;

import org.testng.annotations.Test;

import pageobject.AddEmployeePage;
import pageobject.DashboardPage;
import pageobject.EmployeeListPage;
import pageobject.LoginPage;
import pageobject.PIMPage;

public class TC001 extends BaseClass {

    @Test(priority = 0)
    public void addThreeEmployees() throws InterruptedException {
        
    	// Login Flow
        LoginPage lp = new LoginPage(driver);
        lp.setUsername("Admin");
        lp.setPassword("admin123");
        lp.clickLogin();

        // Navigate to PIM Module
        DashboardPage dp = new DashboardPage(driver);
        dp.clickPIM();

        PIMPage pp = new PIMPage(driver);

        // Add/Verify Employees
        pp.clickAddEmployee();
        AddEmployeePage aep = new AddEmployeePage(driver);

        String f1 = randomFirstName();
        String l1 = randomLastName();

        aep.enterFirstName(f1);
        aep.enterLastName(l1);
        aep.clickSave();
        System.out.println("1 emp added");

        Thread.sleep(3000);

        pp.clickEmployeeList();

        EmployeeListPage ep = new EmployeeListPage(driver);

        ep.enterEmployeeName(f1);
        Thread.sleep(3000);
        String getemp1 = ep.getAutoCompleteDropdownText();
        System.out.println("Emp1: " + getemp1);

        if (getemp1.contains(f1)) {
            System.out.println("Name Verified");
        }

        // Employee 2
        pp.clickAddEmployee();

        String f2 = randomFirstName();
        String l2 = randomLastName();

        aep.enterFirstName(f2);
        aep.enterLastName(l2);
        aep.clickSave();
        System.out.println("2 emp added");

        Thread.sleep(3000);

        pp.clickEmployeeList();

        ep.enterEmployeeName(f2);
        Thread.sleep(3000);
        String getemp2 = ep.getAutoCompleteDropdownText();
        System.out.println("Emp2: " + getemp2);

        if (getemp2.contains(f2)) {
            System.out.println("Name Verified");
        }

        // Employee 3
        pp.clickAddEmployee();

        String f3 = randomFirstName();
        String l3 = randomLastName();

        aep.enterFirstName(f3);
        aep.enterLastName(l3);
        aep.clickSave();
        System.out.println("3 emp added");

        Thread.sleep(3000);

        pp.clickEmployeeList();

        ep.enterEmployeeName(f3);
        Thread.sleep(3000);
        String getemp3 = ep.getAutoCompleteDropdownText();
        System.out.println("Emp3: " + getemp3);

        if (getemp3.contains(f3)) {
            System.out.println("Name Verified");
        }

        // Employee 4
        pp.clickAddEmployee();

        String f4 = randomFirstName();
        String l4 = randomLastName();

        aep.enterFirstName(f4);
        aep.enterLastName(l4);
        aep.clickSave();
        System.out.println("4 emp added");

        Thread.sleep(3000);

        pp.clickEmployeeList();

        ep.enterEmployeeName(f4);
        Thread.sleep(3000);
        String getemp4 = ep.getAutoCompleteDropdownText();
        System.out.println("Emp4: " + getemp4);

        if (getemp4.contains(f4)) {
            System.out.println("Name Verified");
            
            //Logout
            ep.clickDropdown();
            ep.clickLogout();
        }
    }
}