
package addBike;

import Main.Main;
import config.config;

public class addBike {
    
    public void insertBike(){
        
        System.out.println("Enter bike name: ");
        String bname = Main.inp.nextLine();
        
        System.out.println("Enter type: ");
        String btype = Main.inp.nextLine();
        
        System.out.println("Enter price: ");
        float bprice = Main.inp.nextFloat();
        
        System.out.println("Enter stock: ");
        int bstock = Main.inp.nextInt();
        
        config con = new config();
        String sql = "INSERT INTO tbl_bike (b_name, b_type, b_price, b_stock) VALUES (?, ?, ?, ?)";
        con.addRecord(sql, bname, btype, bprice, bstock);
    }
}
