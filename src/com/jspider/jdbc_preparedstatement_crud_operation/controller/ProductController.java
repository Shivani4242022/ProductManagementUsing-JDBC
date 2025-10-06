package com.jspider.jdbc_preparedstatement_crud_operation.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.Scanner;

import com.jspider.jdbc_preparedstatement_crud_operation.connection.ProductConnection;
import com.jspider.jdbc_preparedstatement_crud_operation.entity.Product;

public class ProductController {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Connection con = ProductConnection.getProductConnection();

		while (true) {

			System.out.println("1.INSERT\n2.DISPLAYALL\n3.DELETE");
			System.out.println("ENTER YOUR OPTION: ");
			int option = sc.nextInt();

			switch (option) {

			case 1: {
				System.out.println("enter product details:");

				System.out.println("enter id: ");
				int id = sc.nextInt();
				sc.nextLine();

				System.out.println("enter name: ");
				String name = sc.nextLine();
				

				System.out.println("enter color: ");
				String color = sc.nextLine();
				

				System.out.println("enter price: ");
				double price = sc.nextDouble();

				System.out.println("enter mfd: ");
				String mfd1 = sc.next();
				LocalDate mfd = LocalDate.parse(mfd1);

				System.out.println("enter expd: ");
				String expd1 = sc.next();
				LocalDate expd = LocalDate.parse(expd1);

				try {
					String insertProductQuery = "insert into product(id,name,color,price,mfd,expd)values(?,?,?,?,?,?)";

					PreparedStatement ps = con.prepareStatement(insertProductQuery);

					ps.setInt(1, id);
					ps.setString(2, name);
					ps.setString(3, color);
					ps.setDouble(4, price);
					ps.setObject(5, mfd);
					ps.setObject(6, expd);

					int a = ps.executeUpdate();
					String msg = a > 0 ? "Data Inserted successfully!!" : "Something went wrong";
					System.out.println(msg);
					System.out.println();

				} catch (SQLException e) {

					e.printStackTrace();
				}

			}
				break;
				
			case 2: {
				
				String displayProductQuery="select* from product";
				
				try {
					Statement st=con.createStatement();
					
					ResultSet set=st.executeQuery(displayProductQuery);
					
					while(set.next()) {
						int id=set.getInt("id");
						String name=set.getString("name");
						String color=set.getString("color");
						double price=set.getDouble("price");
						LocalDate mfd=set.getDate("mfd").toLocalDate();
						LocalDate expd=set.getDate("expd").toLocalDate();
						
						Product product=new Product();
						product.setId(id); product.setName(name); product.setColor(color);
						product.setPrice(price); product.setMfd(mfd); product.setExpd(expd);
						
						System.out.print("Product id is: "+product.getId()+" | "); System.out.print("Product name is:"+product.getName()+" | ");
						System.out.println("Product color is: "+product.getColor()+" | "); System.out.print("Product price is: "+product.getPrice()+" | "); 
						System.out.print("Mfd is: "+product.getMfd()+" | "); System.out.println("Expd is: "+product.getExpd()+" | \n"); 
						
					}
					
					
					
				} catch (SQLException e) {
					
					e.printStackTrace();
				}
				

			}
				break;
				
			case 3: {
				
				System.out.println("enter id to delete particular data");
				int idtodelete=sc.nextInt();
				
				
				
				try {
					String query="Delete from product where id=?";
					PreparedStatement pt=con.prepareStatement(query);
					pt.setInt(1, idtodelete);
					
				int a=	pt.executeUpdate();
				String msg = a > 0 ? "Data deleted successfully!!" : "Something went wrong";
				System.out.println(msg);
				System.out.println();
				
						
				} catch (SQLException e) {
	               e.printStackTrace();
				}
				
			}
				break;
			}
		}

	}

}
