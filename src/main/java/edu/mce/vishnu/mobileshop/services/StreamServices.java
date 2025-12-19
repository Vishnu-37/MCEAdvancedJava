package edu.mce.vishnu.mobileshop.services;

import edu.mce.vishnu.mobileshop.models.Mobile;
import edu.mce.vishnu.mobileshop.repositories.MobileRepository;

import java.util.List;
import java.util.Scanner;

public class StreamServices {
    private MobileRepository repo;
    private Scanner scan;
    private List<Mobile> mobiles;

    public StreamServices(){
        repo=new MobileRepository();
        scan=new Scanner(System.in);
        mobiles=repo.readMobiles();
    }
    public void ShowAllMobiles(){
        for(int index=0;index<mobiles.size();index++)
            System.out.println(mobiles.get(index));

    }
    public void FilterMobilesByBrand() {
        String brand;
        System.out.println("Enter Brand to Filter:");
        brand = scan.nextLine();
    }
}
