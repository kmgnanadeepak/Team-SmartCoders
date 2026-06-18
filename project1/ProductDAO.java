package project1;

import java.sql.*;

public class ProductDAO {

    public void saveProduct(Product product) {

        String sql =
                "INSERT INTO products(name,current_stock,reorder_level,max_capacity) VALUES(?,?,?,?)";

        try(Connection con = DBconnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.name);
            ps.setInt(2, product.currentStock);
            ps.setInt(3, product.reorderLevel);
            ps.setInt(4, product.maxCapacity);

            ps.executeUpdate();

            System.out.println("Product Saved");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void displayInventoryReport() {

        String sql = "SELECT * FROM products";

        try(Connection con = DBconnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n===== INVENTORY REPORT =====");

            while(rs.next()) {

                String name = rs.getString("name");
                int stock = rs.getInt("current_stock");
                int reorder = rs.getInt("reorder_level");
                int capacity = rs.getInt("max_capacity");

                System.out.println("\nProduct: " + name);

                if(stock <= reorder) {

                    int orderQty = capacity - stock;

                    System.out.println("Status: REORDER REQUIRED");
                    System.out.println("Quantity To Order: " + orderQty);

                } else {

                    System.out.println("Status: Stock Sufficient");
                }
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}