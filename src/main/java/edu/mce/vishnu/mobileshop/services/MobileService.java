package edu.mce.vishnu.mobileshop.services;

import edu.mce.vishnu.mobileshop.models.Mobile;
import edu.mce.vishnu.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class MobileService {
    private MobileRepository repo;
    private Scanner scan;

    public MobileService() {
        repo = new MobileRepository();
        scan = new Scanner(System.in);

    }

    public void readMobiles() {
        List<Mobile> mobiles = repo.readMobiles();
        System.out.printf("%-10s%-15s%-25s%-10s%-15s%n", "Id", "Brand", "Model", "Year_launched", "Price");
        for (Mobile mobile : mobiles) {
            System.out.println(mobile);

        }
    }

    public void createMobile() {
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Brand:");
        mobile.setBrand(scan.nextLine());
        System.out.println("Enter Mobile Model");
        mobile.setModel(scan.nextLine());
        System.out.println("Enter Mobile Year_launched");
        mobile.setYear_launched(scan.nextInt());
        scan.nextLine();
        System.out.println("Enter Mobile Price");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();
        repo.createMobile(mobile);
        System.out.println("Mobile Created Successfully");

    }

    public void updateMobile() {
        Mobile mobile = new Mobile();
        System.out.println("Enter Mobile Id to Update:");
        mobile.setId(scan.nextLong());scan.nextLine();
        System.out.println("Enter updated Brand value:");
        mobile.setBrand(scan.nextLine());
        System.out.println("Enter updated Mobile Model value");
        mobile.setModel(scan.nextLine());
        System.out.println("Enter updated Mobile Year_launched value");
        mobile.setYear_launched(scan.nextInt());
        scan.nextLine();
        System.out.println("Enter  updated Mobile Price value");
        mobile.setPrice(scan.nextDouble());
        scan.nextLine();
        repo.updateMobile(mobile);
        System.out.println("Mobile updated Successfully");
    }


    public void deleteMobile() {
        Long id;
        System.out.println("Enter Mobile Id to Delete:");
        id = scan.nextLong();scan.nextLine();
        repo.deleteMobile(id);
        System.out.println("Mobile Deleted Successfully");

    }
    public void readMobile(){
        Long id;
        System.out.println("Enter Mobile Id:");
        id = scan.nextLong();scan.nextLine();
        Mobile mobile=repo.readMobile(id);
        System.out.printf("%-10s%-15s%-25s%-10s%-15s%n", "Id", "Brand", "Model", "Year_launched", "Price");
        System.out.println(mobile);

    }
}
