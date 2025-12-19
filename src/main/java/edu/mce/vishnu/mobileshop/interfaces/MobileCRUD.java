package edu.mce.vishnu.mobileshop.interfaces;

import edu.mce.vishnu.mobileshop.models.Mobile;

import java.util.List;

public interface MobileCRUD {
    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    int updateMobile(Mobile mobile);
    int deleteMobile(Long id);
    Mobile readMobile(Long id);
}
