import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Bill3 extends Frame implements ActionListener
{
	Label l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15;
	TextField t1,t2,t3,tcock,tcof,tlime,ttea,tcoke,tmang,tpis,tchoco,tvan;
	Checkbox chkCocktail,chkCoffee,chkLimeJuice,chkTea,chkCoke,chkMango,chkPista,chkChoco,chkVan;
	Button b1, b2;
	Panel p1,p2,p3,p4,p5,p6,p7,p8;
	TextArea ta;

	Bill3()
	{
		setLayout(new GridLayout(8,1,10,10));
		setSize(700,700);
		
		l1=new Label("Bill No. :");
		l2=new Label("Date :");
		l3=new Label("Customer Name :");
		l4=new Label("Ice Cream :");
		l5=new Label("Choose Flavour");
		l6=new Label("$2");
		l7=new Label("$4");
		l8=new Label("$3");
		l9=new Label("$6");
		l10=new Label("$5");
		l11=new Label("$3");
		l12=new Label("Choose Beverages");
		l13=new Label("Enter quantity");
		l14=new Label(" ");
		l15=new Label("Enter quantity");

		t1=new TextField(20);
		t2=new TextField(20);t2.setText(new Date().toString());
		t3=new TextField(20);
		tcock=new TextField(20);
		tcof=new TextField(20);
		ttea=new TextField(20);
		tmang=new TextField(20);
		tvan=new TextField(20);
		tlime=new TextField(20);
		tcoke=new TextField(20);
		tpis=new TextField(20);
		tchoco=new TextField(20);

		ta=new TextArea(30,50);
		
		chkCocktail =new Checkbox ("Cocktail");
		chkCoffee =new Checkbox("Coffee");
		chkLimeJuice =new Checkbox("LimeJuice");
		chkTea =new Checkbox("Tea");
		chkCoke =new Checkbox("Coke");

		chkMango =new Checkbox("Mango");
		chkPista =new Checkbox("Pista");
		chkVan =new Checkbox("Vanilla");
		chkChoco =new Checkbox("Choco");

		p1=new Panel();
		p1.setLayout(new GridLayout(1,4,5,5));
		p2=new Panel();
		p2.setLayout(new GridLayout(1,2,5,5));
		p3=new Panel();
		p3.setLayout(new GridLayout(5,3,5,5));
		p4=new Panel();
		p4.setLayout(new GridLayout(1,2,5,5));
		p5=new Panel();
		p5.setLayout(new GridLayout(4,1,5,5));
		p6=new Panel();
		p6.setLayout(new GridLayout(1,2,5,5));
		p7=new Panel();
		p7.setLayout(new GridLayout(1,1,5,5));
		p8=new Panel();
		p8.setLayout(new GridLayout(1,3,5,5));
		
		
		b1=new Button("Total");
		b2=new Button("Cancel");
	
		p1.add(l1);
		p1.add(t1);
		p1.add(l2);
		p1.add(t2);
		p2.add(l3);
		p2.add(t3);
		p8.add(l12);p8.add(l14);p8.add(l13);
		p3.add(chkCocktail);p3.add(l6);p3.add(tcock);		
		p3.add(chkTea);p3.add(l7);p3.add(ttea);
		p3.add(chkCoffee);p3.add(l8);p3.add(tcof);
		p3.add(chkCoke);p3.add(l9);p3.add(tcoke);
		p3.add(chkLimeJuice);p3.add(l10);p3.add(tlime);
		p4.add(l4);p4.add(l11);p4.add(l15);
		p5.add(chkMango);p5.add(tmang);
		p5.add(chkPista);p5.add(tpis);
		p5.add(chkVan);p5.add(tvan);
		p5.add(chkChoco);p5.add(tchoco);
		p6.add(b1);
		p6.add(b2);
		p7.add(ta);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		add(p1);
		add(p2);
		add(p8);
		add(p3);
		add(p4);
		add(p5);
		add(p6);
		add(p7);
		
		
		

		setVisible(true);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent we)
			{
				System.exit(0);
			}
		});
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		Double ord=0.0;
		String bev="";
		String ice="";
		if(ae.getSource()==b1)
		{
			if(chkCocktail.getState()==true)
			{
				bev+=" Cocktail\n";
				ord+=(2*Integer.parseInt(tcock.getText()));
			}
			
			if(chkTea.getState()==true)
			{
				bev+=" Tea\n";
				ord+=(4*Integer.parseInt(ttea.getText()));
			}
			
			if(chkCoffee.getState()==true)
			{
				bev+=" Coffee\n";
				ord+=(3*Integer.parseInt(tcof.getText()));
			}
			
			if(chkCoke.getState()==true)
			{
				bev+=" Coke\n";
				ord+=(6*Integer.parseInt(tcoke.getText()));
			}
			
			if(chkLimeJuice.getState()==true)
			{
				bev+=" Lime Juice\n";
				ord+=(5*Integer.parseInt(tlime.getText()));
			}
			if(chkMango.getState()==true)
			{
				ice+=" Mango\n";
				ord+=(3*Integer.parseInt(tmang.getText()));
			}
			if(chkPista.getState()==true)
			{
				ice+=" Pista\n";
				ord+=(3*Integer.parseInt(tpis.getText()));
			}
			if(chkVan.getState()==true)
			{
				ice+=" Vanilla\n";
				ord+=(3*Integer.parseInt(tvan.getText()));
			}
			if(chkChoco.getState()==true)
			{
				ice+=" Chocolate\n";
				ord+=(3*Integer.parseInt(tchoco.getText()));
			}
			ta.setText("Bill no. "+t1.getText()+"\n"+"Date and Time - "+t2.getText()+"\n"+
					"\nName of the customer -\n"+t3.getText()+"\n"+
					"\nOrdered Beverages\n"+bev+"\nOrdered Ice-Creams\n"+ice+"\n"+
					"Total Cost - "+"$"+ord);
			
			
		
			
		}
		else
		{
			t1.setText("");
			t2.setText("");
			t3.setText("");
			tmang.setText("");
			tchoco.setText("");
			tlime.setText("");
			tvan.setText("");
			tpis.setText("");
			tcof.setText("");
			tcoke.setText("");
			ttea.setText("");
			tcock.setText("");
			chkCocktail.setState(false);
			chkTea.setState(false);
			chkCoke.setState(false);
			chkCoffee.setState(false);
			chkLimeJuice.setState(false);
			chkPista.setState(false);
			chkMango.setState(false);
			chkVan.setState(false);
			chkChoco.setState(false);		
			ta.setText("");
		}
	}

	public static void main(String args[])
	{
		new Bill3();
	}
}		
		