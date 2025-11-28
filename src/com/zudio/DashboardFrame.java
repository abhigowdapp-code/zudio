package com.zudio;

import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class DashboardFrame extends JFrame {

    private ProductDAO dao = new ProductDAO();

    public DashboardFrame() {
        setTitle("ZUDIO DASHBOARD");
        setSize(500,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4,2,10,10));

        JButton btnAdd = new JButton("Add Product");
        JButton btnView = new JButton("View Products");
        JButton btnSearch = new JButton("Search Product");
        JButton btnUpdate = new JButton("Update Product");
        JButton btnDelete = new JButton("Delete Product");
        JButton btnCart = new JButton("Add To Cart");
        JButton btnBill = new JButton("Generate Bill");
        JButton btnExit = new JButton("Exit");

        add(btnAdd); add(btnView);
        add(btnSearch); add(btnUpdate);
        add(btnDelete); add(btnCart);
        add(btnBill); add(btnExit);

        btnAdd.addActionListener(e -> addProduct());
        btnView.addActionListener(e -> viewProducts());
        btnSearch.addActionListener(e -> searchProduct());
        btnUpdate.addActionListener(e -> updateProduct());
        btnDelete.addActionListener(e -> deleteProduct());
        btnCart.addActionListener(e -> addToCart());
        btnBill.addActionListener(e -> generateBill());
        btnExit.addActionListener(e -> System.exit(0));
    }

    private void addProduct(){
        JTextField name = new JTextField();
        JTextField cat = new JTextField();
        JTextField price = new JTextField();
        JTextField qty = new JTextField();

        Object[] msg = {"Name:", name, "Category:", cat, "Price:", price, "Quantity:", qty};
        int option = JOptionPane.showConfirmDialog(this,msg,"Add Product",JOptionPane.OK_CANCEL_OPTION);
        if(option==JOptionPane.OK_OPTION){
            dao.addProduct(new Product(name.getText(), cat.getText(),
                    Double.parseDouble(price.getText()), Integer.parseInt(qty.getText())));
            JOptionPane.showMessageDialog(this,"Product Added!");
        }
    }

    private void viewProducts(){
        try{
            ResultSet rs = dao.getAllProducts();
            StringBuilder sb = new StringBuilder();
            while(rs.next()){
                sb.append("ID:").append(rs.getInt("id"))
                  .append(" | ").append(rs.getString("name"))
                  .append(" | ").append(rs.getString("category"))
                  .append(" | ₹").append(rs.getDouble("price"))
                  .append(" | Qty:").append(rs.getInt("quantity"))
                  .append("\n");
            }
            JTextArea area = new JTextArea(sb.toString());
            area.setEditable(false);
            JOptionPane.showMessageDialog(this,new JScrollPane(area),"Product List",JOptionPane.INFORMATION_MESSAGE);
        } catch(Exception e){ e.printStackTrace(); }
    }

    private void searchProduct(){
        String idStr = JOptionPane.showInputDialog(this,"Enter Product ID:");
        if(idStr!=null){
            Product p = dao.getProductById(Integer.parseInt(idStr));
            if(p!=null) JOptionPane.showMessageDialog(this,"Found: "+p.getName()+" | ₹"+p.getPrice());
            else JOptionPane.showMessageDialog(this,"Product Not Found!");
        }
    }

    private void updateProduct(){
        String idStr = JOptionPane.showInputDialog(this,"Enter Product ID to Update:");
        if(idStr!=null){
            Product p = dao.getProductById(Integer.parseInt(idStr));
            if(p!=null){
                JTextField name = new JTextField(p.getName());
                JTextField cat = new JTextField(p.getCategory());
                JTextField price = new JTextField(""+p.getPrice());
                JTextField qty = new JTextField(""+p.getQuantity());
                Object[] msg = {"Name:", name,"Category:", cat,"Price:", price,"Quantity:", qty};
                int option = JOptionPane.showConfirmDialog(this,msg,"Update Product",JOptionPane.OK_CANCEL_OPTION);
                if(option==JOptionPane.OK_OPTION){
                    p.setName(name.getText()); p.setCategory(cat.getText());
                    p.setPrice(Double.parseDouble(price.getText())); p.setQuantity(Integer.parseInt(qty.getText()));
                    dao.updateProduct(p);
                    JOptionPane.showMessageDialog(this,"Product Updated!");
                }
            } else JOptionPane.showMessageDialog(this,"Product Not Found!");
        }
    }

    private void deleteProduct(){
        String idStr = JOptionPane.showInputDialog(this,"Enter Product ID to Delete:");
        if(idStr!=null){
            dao.deleteProduct(Integer.parseInt(idStr));
            JOptionPane.showMessageDialog(this,"Product Deleted!");
        }
    }

    private void addToCart(){
        String idStr = JOptionPane.showInputDialog(this,"Enter Product ID to Add to Cart:");
        if(idStr!=null){
            String qtyStr = JOptionPane.showInputDialog(this,"Enter Quantity:");
            if(qtyStr!=null){
                dao.addToCart(Integer.parseInt(idStr), Integer.parseInt(qtyStr));
                JOptionPane.showMessageDialog(this,"Added to Cart!");
            }
        }
    }

    private void generateBill(){
        try{
            ResultSet rs = dao.getCartProducts();
            StringBuilder sb = new StringBuilder();
            double total = 0;
            while(rs.next()){
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int qty = rs.getInt("quantity");
                sb.append(name).append(" x ").append(qty).append(" = ₹").append(price*qty).append("\n");
                total += price*qty;

                // update stock
                dao.updateProductStock(rs.getInt("product_id"), qty);
            }
            sb.append("\nTOTAL: ₹").append(total);
            JOptionPane.showMessageDialog(this,sb.toString(),"Bill",JOptionPane.INFORMATION_MESSAGE);
            dao.clearCart();
        } catch(Exception e){ e.printStackTrace(); }
    }
}
	