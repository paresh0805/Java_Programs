import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Bill1 extends Frame implements ActionListener
{
	Label l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
	TextField t1,t2,t3;
	Checkbox chkCocktail ,chkCoffee,chkLimeJuice,chkTea,chkCoke,chkMango,chkPista,chkChoco,chkVan;
	CheckboxGroup cbg;
	Button b1, b2;
	Panel p1,p2,p3,p4,p5,p6,p7,p8;
	TextArea ta;

	Bill1()
	{
		setLayout(new GridLayout(7,1,10,10));
		setSize(600,600);
		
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
		l12=new Label("Choose Beverage");
		t1=new TextField(20);
		t2=new TextField(20);t2.setText(new Date().toString());
		t3=new TextField(20);
		cbg=new CheckboxGroup();
		ta=new TextArea(30,60);
		
		chkCocktail =new Checkbox ("Cocktail");
		chkCoffee =new Checkbox("Coffee");
		chkLimeJuice =new Checkbox("LimeJuice");
		chkTea =new Checkbox("Tea");
		chkCoke =new Checkbox("Coke");

		chkMango =new Checkbox("Mango",cbg,false);
		chkPista =new Checkbox("Pista",cbg,false);
		chkVan =new Checkbox("Van",cbg,false);
		chkChoco =new Checkbox("Choco",cbg,false);

		p1=new Panel();
		p1.setLayout(new GridLayout(1,4,10,10));
		p2=new Panel();
		p2.setLayout(new GridLayout(1,2,10,10));
		p3=new Panel();
		p3.setLayout(new GridLayout(5,2,10,10));
		p4=new Panel();
		p4.setLayout(new GridLayout(1,2,10,10));
		p5=new Panel();
		p5.setLayout(new GridLayout(4,1,10,10));
		p6=new Panel();
		p6.setLayout(new GridLayout(1,2,10,10));
		p7=new Panel();
		p7.setLayout(new GridLayout(1,1,10,10));
		p8=new Panel();
		p8.setLayout(new GridLayout(1,1,10,10));
		
		
		b1=new Button("Total");
		b2=new Button("Cancel");
	
		p1.add(l1);
		p1.add(t1);
		p1.add(l2);
		p1.add(t2);
		p2.add(l3);
		p2.add(t3);
		p8.add(l12);
		p3.add(chkCocktail);p3.add(l6);		
		p3.add(chkTea);p3.add(l7);
		p3.add(chkCoffee);p3.add(l8);
		p3.add(chkCoke);p3.add(l9);
		p3.add(chkLimeJuice);p3.add(l10);
		p4.add(l4);p4.add(l11);
		p5.add(chkMango);
		p5.add(chkPista);
		p5.add(chkVan);
		p5.add(chkChoco);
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
		if(ae.getSource()==b1)
		{
			if(chkCocktail.getState()==true)
			{
				ord+=2;
			}
			
			if(chkTea.getState()==true)
			{
				ord+=4;
			}
			
			if(chkCoffee.getState()==true)
			{
				ord+=3;
			}
			
			if(chkCoke.getState()==true)
			{
				ord+=6;
			}
			
			if(chkLimeJuice.getState()==true)
			{
				ord+=5;
			}
			if(chkMango.getState()==true)
			{
				ord+=3;
			}
			else if(chkPista.getState()==true)
			{
				ord+=3;
			}
			else if(chkVan.getState()==true)
			{
				ord+=3;
			}
			else if(chkChoco.getState()==true)
			{
				ord+=3;
			}
			ta.setText("$"+ord);
			
			
		
			
		}
		else
		{
			t1.setText("");
			t2.setText("");
			t3.setText("");
			chkCocktail.setState(false);
			chkTea.setState(false);
			chkCoke.setState(false);
			chkCoffee.setState(false);
			chkLimeJuice.setState(false);
			chkPista.setState(false);
			chkMango.setState(false);
			chkVan.setState(false);
			chkChoco.setState(false);		
			
		}
	}

	public static void main(String args[])
	{
		new Bill1();
	}
}		
		