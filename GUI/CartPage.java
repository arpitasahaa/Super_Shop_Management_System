package GUI;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;

import Entity.*;
import EntityList.*;
import java.util.Arrays;
import java.util.ArrayList;
import File.*;

public class CartPage extends JFrame implements ActionListener{
	JPanel panel;
	JLabel productHeader, customerHeader, customerName, customerStatus,
    	cStatus, customerMembership, cMembership, totalPrice, tPrice, cQuantity;
	JTextField customerNameField;
	JButton backbtn, checkBtn, plusBtn, minBtn, clearQBtn, addBtn, removeBtn, buyBtn;
	JTable table, table1, table2;
	DefaultTableModel model, model1, model2;
	Cursor cursor;
	
	Dashboard dashboard;
	ProductList products;
	CustomerList customers;
	
	// fonts
	Font font = new Font("poppins", Font.PLAIN, 19);
	Font boldFont = new Font("roboto", Font.BOLD, 24);
	
    // colors
	Color greenColor = new Color(0,204,0);
	Color blueColor = new Color(25, 113, 255);
	Color redColor = new Color(250, 20, 20);
	
	public CartPage(Dashboard dashboard, ProductList products, CustomerList customers){
		super("Super Shop Management System - Sales Panel");
		this.dashboard = dashboard;
		this.products = products;
		this.customers = customers;
		initialization();
		
		// product Header
		productHeader = new JLabel("OUR PRODUCT LISTS");
		productHeader.setBounds(50,5, 300, 40);
		productHeader.setFont(boldFont);
		productHeader.setForeground(blueColor);
		this.add(productHeader);
		
		// customer Header
		customerHeader = new JLabel("CHECK CUSTOMER INFO");
		customerHeader.setBounds(550, 5, 400, 40);
		customerHeader.setFont(boldFont);
		customerHeader.setForeground(blueColor);
		this.add(customerHeader);
		
		// customer name check
		customerName = new JLabel("Customer Name");
		customerName.setBounds(500, 50, 200, 30);
		customerName.setFont(font);
		this.add(customerName);
		
		// customer name field
		customerNameField = new JTextField();
		customerNameField.setBounds(650, 50, 200, 35);
		customerNameField.setFont(font);
		this.add(customerNameField);
		
		// customer status label
		customerStatus = new JLabel("Customer Status :");
		customerStatus.setBounds(500, 95, 200, 30);
		customerStatus.setFont(font);
		this.add(customerStatus);
		// status
		cStatus = new JLabel("New Customer");
		cStatus.setBounds(800, 95, 200, 30);
		cStatus.setFont(font);
		this.add(cStatus);
		
		// customer membership label
		customerMembership = new JLabel("Customer Membership :");
		customerMembership.setBounds(500, 125, 250, 30);
		customerMembership.setFont(font);
		this.add(customerMembership);
		// membership
		cMembership = new JLabel("Regular");
		cMembership.setBounds(800, 125, 200, 30);
		cMembership.setFont(font);
		this.add(cMembership);
		
		// customer total price label
		totalPrice = new JLabel("Total Price :");
		totalPrice.setBounds(500, 160, 250, 30);
		totalPrice.setFont(font);
		this.add(totalPrice);
		// total price
		tPrice = new JLabel("0.0");
		tPrice.setBounds(800, 160, 200, 30);
		tPrice.setFont(font);
		this.add(tPrice);
		
		// create Cursor
        cursor = new Cursor(Cursor.HAND_CURSOR);
		
		// check button
		checkBtn = new JButton("CHECK");
		checkBtn.setBounds(870, 50, 80, 35);
		checkBtn.setFont(font);
		checkBtn.setForeground(Color.WHITE);
		checkBtn.setCursor(cursor);
		checkBtn.setBackground(blueColor);
		checkBtn.setBorder(new EmptyBorder(0,0,0,0));
		checkBtn.addActionListener(this);
		this.add(checkBtn);
		
		// clear quantity button
		clearQBtn = new JButton("CLEAR");
		clearQBtn.setBounds(155,610,80,35);
		clearQBtn.setFont(font);
		clearQBtn.setForeground(Color.WHITE);
		clearQBtn.setCursor(cursor);
		clearQBtn.setBackground(blueColor);
		clearQBtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		clearQBtn.addActionListener(this);
		this.add(clearQBtn);
		
		// min button
		minBtn = new JButton("-");
		minBtn.setBounds(245,610,35,35);
		minBtn.setFont(new Font("poppins", Font.BOLD, 28));
		minBtn.setForeground(Color.WHITE);
		minBtn.setCursor(cursor);
		minBtn.setBackground(blueColor);
		minBtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		minBtn.addActionListener(this);
		this.add(minBtn);
		
		// count quantity
		cQuantity = new JLabel("0");
		cQuantity.setBounds(290, 610, 50, 35);
		cQuantity.setFont(font);
		this.add(cQuantity);
		
		// plus button
		plusBtn = new JButton("+");
		plusBtn.setBounds(345,610,35,35);
		plusBtn.setFont(new Font("poppins", Font.BOLD, 28));
		plusBtn.setForeground(Color.WHITE);
		plusBtn.setCursor(cursor);
		plusBtn.setBackground(blueColor);
		plusBtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		plusBtn.addActionListener(this);
		this.add(plusBtn);
		
		// add button
		addBtn = new JButton("ADD");
		addBtn.setBounds(390,610,80,35);
		addBtn.setFont(font);
		addBtn.setForeground(Color.WHITE);
		addBtn.setCursor(cursor);
		addBtn.setBackground(greenColor);
		addBtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		addBtn.addActionListener(this);
		this.add(addBtn);
		
		// remove button
		removeBtn = new JButton("REMOVE");
		removeBtn.setBounds(500,610,100,35);
		removeBtn.setFont(font);
		removeBtn.setForeground(Color.WHITE);
		removeBtn.setCursor(cursor);
		removeBtn.setBackground(redColor);
		removeBtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		removeBtn.addActionListener(this);
		this.add(removeBtn);
		
		// buy button
		buyBtn = new JButton("BUY");
		buyBtn.setBounds(870,610,80,35);
		buyBtn.setFont(font);
		buyBtn.setForeground(Color.WHITE);
		buyBtn.setCursor(cursor);
		buyBtn.setBackground(greenColor);
		buyBtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		buyBtn.addActionListener(this);
		this.add(buyBtn);
		
		//back btn create
		backbtn = new JButton("BACK");
		backbtn.setBounds(20,610,80,35);
		backbtn.setFont(font);
		backbtn.setForeground(Color.WHITE);
		backbtn.setCursor(cursor);
		backbtn.setBackground(redColor);
		backbtn.setBorder(new EmptyBorder(0, 0, 0, 0));
		backbtn.addActionListener(this);
		this.add(backbtn);
		
		panel = new JPanel();
		panel.setLayout(null);
		panel.setSize(2000,1000);
		panel.setBackground(new Color(240, 245, 245));
		this.add(panel);
		productTable();
		cartTable();
		this.setVisible(true);
	}
	
	public void initialization(){
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setSize(1000, 700);
		this.setLocation(300, 70);
		this.setLayout(null);
	}
	
	public void productTable(){
		model = new DefaultTableModel(){
			public boolean isCellEditable(int row, int column){ return false; }
		};
		model.addColumn("ID");
		model.addColumn("NAME");
		model.addColumn("PRICE");
		model.addColumn("IN STOCK");
		model.addColumn("SEASON");
		model.addColumn("DRINK");
		model.addColumn("FISH/MEAT");
		

		table = new JTable(model);
		table.setFont(new Font("poppins", Font.PLAIN, 13));
		table.getTableHeader().setFont(new Font("poppins", Font.PLAIN, 13));
		table.setBounds(0,0,400,500);
		table.setRowHeight(35);
		table.setBackground(new Color(174,247,255));
		table.setSelectionBackground(new Color(200, 200, 230));


        JScrollPane scrollpane = new JScrollPane(table);
		scrollpane.setBounds(20,50,450,550);
		
		ArrayList <Product> allProducts =  products.getAll();
		for(int i=0;i<allProducts.size();i++){
			Product c = allProducts.get(i);
			if( c instanceof VegetableAndFruit){
				VegetableAndFruit v = (VegetableAndFruit) c;
				model.addRow(new Object[]{v.getProductId(),v.getProductName(),v.getProductPrice(),v.getQuantity(),v.getSeason(),"-","-"});
			}
			else if(c instanceof MeatAndFish){
				MeatAndFish m = (MeatAndFish) c;
				model.addRow(new Object[]{m.getProductId(),m.getProductName(),m.getProductPrice(),m.getQuantity(),"-","-",m.getCatagory()});
			}
			else if(c instanceof Drinks){
				Drinks d = (Drinks) c;
				model.addRow(new Object[]{d.getProductId(),d.getProductName(),d.getProductPrice(),d.getQuantity(),"-",d.getDrinktype(),"-"});
			}
		}
		
		panel.add(scrollpane);
	}
	
	
	public void cartTable(){
		model2 = new DefaultTableModel(){
			public boolean isCellEditable(int row, int column){ return false; }
		};
		model2.addColumn("ID");
		model2.addColumn("NAME");
		model2.addColumn("PRICE");
		model2.addColumn("QUANTITY");
		

		table2 = new JTable(model2);
		table2.setFont(new Font("poppins", Font.PLAIN, 15));
		table2.getTableHeader().setFont(new Font("poppins", Font.PLAIN, 15));
		table2.setBounds(0,0,400,500);
		table2.setRowHeight(35);
		table2.setBackground(new Color(174,247,255));
		table2.setSelectionBackground(new Color(200, 200, 230));


        JScrollPane scrollpane = new JScrollPane(table2);
		scrollpane.setBounds(500,200,450,400);
		
		
		panel.add(scrollpane);
	}
	
	public void updateFile(){
    	int rows = model.getRowCount();
    	String allLines = "";
    	for(int i= 0; i < rows; i++){
    	   String id = table.getModel().getValueAt(i,0).toString();
		   String name = table.getModel().getValueAt(i,1).toString();
		   String price = table.getModel().getValueAt(i,2).toString();
		   String quantity = table.getModel().getValueAt(i,3).toString();
		   String season = table.getModel().getValueAt(i,4).toString();
		   String drinkType = table.getModel().getValueAt(i,5).toString();
		   String meatandfish = table.getModel().getValueAt(i,6).toString();
		   String line;
		   if(i<rows-1){
					 line = id+";"+name+";"+price+";"+quantity+";"+season+";"+drinkType+";"+meatandfish+"\n";
				}
				else{
					 line = id+";"+name+";"+price+";"+quantity+";"+season+";"+drinkType+";"+meatandfish;
				}
				allLines+= line;
		}
			FileIO.writeInFile(allLines,"./File/products.txt",false);
    }
	
	public void actionPerformed(ActionEvent e){
		if(checkBtn == e.getSource()){
			String name = customerNameField.getText().trim();
			int cusStatus = FileIO.checkCustomer(name,"./File/Customers.txt");
			String memStatus = FileIO.checkMembership(name,"./File/Customers.txt");
			if(cusStatus == 1){
				cStatus.setText(name);
				cMembership.setText(memStatus);
				customerNameField.setText("");
			}
			else {
				cStatus.setText("New Customer");
				cMembership.setText("Regular");
				customerNameField.setText("");
			}
		}
		
		int count = Integer.parseInt(cQuantity.getText());
		if(plusBtn == e.getSource()){
			count += 1;
			String countQ = String.valueOf(count);
			cQuantity.setText(countQ);
		}
		if(minBtn == e.getSource()){
			if(count != 0){
				count -= 1;
				String countQ = String.valueOf(count);
				cQuantity.setText(countQ);
			}
		}
		if(clearQBtn == e.getSource()){
			cQuantity.setText("0");
		}
		
		if(addBtn == e.getSource()){
			addToCart(count);
		}
		
		if(removeBtn == e.getSource()){
			removeFromCart();
		}
		
		if(buyBtn == e.getSource()){
			buy();
		}
		
		if(backbtn == e.getSource()){
			// stock is only saved on BUY, so leaving discards an unpaid cart
			dashboard.setVisible(true);
			this.dispose();
		}
	}

	private void addToCart(int count){
		int[] rows = table.getSelectedRows();
		if(rows.length == 0){
			warn("Please select a product");
			return;
		}
		if(count == 0){
			warn("Please increase the quantity");
			return;
		}
		// check every selected product first, so nothing is half added
		for(int row : rows){
			if(stockAt(row) < count){
				warn("Not enough stock for " + model.getValueAt(row,1) + " (available: " + stockAt(row) + ")");
				return;
			}
		}
		for(int row : rows){
			model2.addRow(new Object[]{model.getValueAt(row,0), model.getValueAt(row,1), model.getValueAt(row,2), count});
			model.setValueAt(stockAt(row) - count, row, 3);
		}
		cQuantity.setText("0");
		tPrice.setText(String.valueOf(cartTotal()));
	}

	private void removeFromCart(){
		int[] rows = table2.getSelectedRows();
		if(rows.length == 0){
			warn("Please select an item in the cart");
			return;
		}
		// bottom to top, so the remaining row numbers stay valid
		for(int i = rows.length-1; i >= 0; i--){
			String id = model2.getValueAt(rows[i],0).toString();
			int quantity = Integer.parseInt(model2.getValueAt(rows[i],3).toString());
			for(int p = 0; p < model.getRowCount(); p++){
				if(model.getValueAt(p,0).toString().equals(id)){
					model.setValueAt(stockAt(p) + quantity, p, 3);
					break;
				}
			}
			model2.removeRow(rows[i]);
		}
		tPrice.setText(String.valueOf(cartTotal()));
	}

	private void buy(){
		if(model2.getRowCount() == 0){
			JOptionPane.showMessageDialog(this,"Your Cart Is Empty. Please Add Product!","Empty Cart",JOptionPane.WARNING_MESSAGE );
			return;
		}
		String membership = cMembership.getText();
		double discount = 0;
		if(membership.equalsIgnoreCase("Silver")){
			discount = 0.05;
		}
		else if(membership.equalsIgnoreCase("Gold")){
			discount = 0.10;
		}
		else if(membership.equalsIgnoreCase("Platinum")){
			discount = 0.15;
		}
		double finalPrice = round(cartTotal() * (1 - discount));

		int confirmed = JOptionPane.showConfirmDialog(this, "TOTAL PRICE WITH DISCOUNT : "+finalPrice,"CONFIRM ORDER!",JOptionPane.YES_NO_OPTION);
		// on NO, keep the cart, total and customer as they are
		if(confirmed == JOptionPane.YES_OPTION){
			model2.setRowCount(0);
			updateFile();
			tPrice.setText("0.0");
			cStatus.setText("New Customer");
			cMembership.setText("Regular");
		}
	}

	private int stockAt(int row){
		return Integer.parseInt(model.getValueAt(row,3).toString());
	}

	private double cartTotal(){
		double total = 0;
		for(int i = 0; i < model2.getRowCount(); i++){
			total += Double.parseDouble(model2.getValueAt(i,2).toString())
					* Integer.parseInt(model2.getValueAt(i,3).toString());
		}
		return round(total);
	}

	private double round(double value){
		return Math.round(value * 100) / 100.0;
	}

	private void warn(String message){
		JOptionPane.showMessageDialog(this,message,"Warning",JOptionPane.WARNING_MESSAGE);
	}
}
