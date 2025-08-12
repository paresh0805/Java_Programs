import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Calci2 extends Frame implements ActionListener
{
	Panel p,p1;
	TextField t1;
	Button b1,b2,b3,b4,b5,b6,b7,b8,b9,b0,bplus,bmin,bmul,bdiv,bdot,bequal,btnCE,bsin,bcos,btan;
	double n1=0.0,n2=0.0;
	char op=' ';
	public Calci2()
	{
		setLayout(new GridLayout(2,1,5,5));
		setSize(400,200);
		btnCE=new Button("CE");
		p=new Panel();
		p1=new Panel(); 
		p1.setLayout(new GridLayout(1,2));
		p1.setSize(50,10);
		p.setLayout(new GridLayout(4,4,50,50));
		t1=new TextField(20); 
		t1.setBounds(10,10,10,10); 
		//t1.setSize(50,50);
		p1.add(t1);
		p1.add(btnCE);
		
		

		
		b1=new Button("1");
		b2=new Button("2");
		b3=new Button("3");
		b4=new Button("4");
		b5=new Button("5");
		b6=new Button("6");
		b7=new Button("7");
		b8=new Button("8");
		b9=new Button("9");
		b0=new Button("0");
		bplus=new Button("+");
		bmin=new Button("-");
		bmul=new Button("*");
		bdiv=new Button("/");
		bequal=new Button("=");
		bdot=new Button(".");
		bsin=new Button("sin");
		bcos=new Button("cos");
		btan=new Button("tan");

		p.add(b1);
		p.add(b2);
		p.add(b3);
		p.add(b4);
		p.add(b5);
		p.add(b6);
		p.add(b7);
		p.add(b8);
		p.add(b9);
		p.add(b0);
		p.add(bplus);
		p.add(bmin);
		p.add(bmul);
		p.add(bdiv);
		p.add(bdot);
		p.add(bequal);
		p.add(bsin);
		p.add(bcos);
		p.add(btan);

		add(p1);
		add(p);

		btnCE.addActionListener(this);
		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
		b4.addActionListener(this);
		b5.addActionListener(this);
		b6.addActionListener(this);
		b7.addActionListener(this);
		b8.addActionListener(this);
		b9.addActionListener(this);
		b0.addActionListener(this);
		bplus.addActionListener(this);
		bmin.addActionListener(this);
		bmul.addActionListener(this);
		bdiv.addActionListener(this);
		bequal.addActionListener(this);
		bdot.addActionListener(this);
		bsin.addActionListener(this);
		bcos.addActionListener(this);
		btan.addActionListener(this);




		
		setVisible(true);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent we)
			{
				System.exit(0);
			}
		});


	} //Constructer finish



	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()== btnCE)
		{		
			t1.setText("");			
		}

		if(ae.getSource()== b1)
		{		
			t1.setText(t1.getText()+"1");			
		}
		if(ae.getSource()== b2)
		{		
			t1.setText(t1.getText()+"2");			
		}
		if(ae.getSource()== b3)
		{		
			t1.setText(t1.getText()+"3");			
		}

		if(ae.getSource()== b4)
		{		
			t1.setText(t1.getText()+"4");			
		}

		if(ae.getSource()== b5)
		{		
			t1.setText(t1.getText()+"5");			
		}

		if(ae.getSource()== b6)
		{		
			t1.setText(t1.getText()+"6");			
		}


		if(ae.getSource()== b7)
		{		
			t1.setText(t1.getText()+"7");			
		}

		if(ae.getSource()== b8)
		{		
			t1.setText(t1.getText()+"8");			
		}
		if(ae.getSource()== b9)
		{		
			t1.setText(t1.getText()+"9");			
		}

		if(ae.getSource()== b0)
		{		
			t1.setText(t1.getText()+"0");			
		}

		if(ae.getSource()== bdot)
		{		
			t1.setText(t1.getText()+".");			
		}

		if(ae.getSource()== bplus)
		{	op='+';	
			n1=Double.parseDouble(t1.getText());	
			t1.setText("");		
		}

		if(ae.getSource()== bmin)
		{		
			op='-';
			n1=Double.parseDouble(t1.getText());	
			t1.setText("");		
		}

		if(ae.getSource()== bmul)
		{	
			op='*';	
			n1=Double.parseDouble(t1.getText());
			t1.setText("");				
		}

		if(ae.getSource()== bsin)
		{
			op='s';		
			n1=Double.parseDouble(t1.getText());	
			t1.setText("");			
		}
		
		
		if(ae.getSource()== bdiv)
		{
			op='/';		
			n1=Double.parseDouble(t1.getText());	
			t1.setText("");			
		}

		
		if(ae.getSource()== bcos)
		{
			op='c';	
			n1=Double.parseDouble(t1.getText());	
			t1.setText("");			
		}

		
		if(ae.getSource()== btan)
		{
			op='t';		
			n1=Double.parseDouble(t1.getText());	
			t1.setText("");			
		}




		if(ae.getSource()== bequal)
		{		
			n2=Double.parseDouble(t1.getText());
			switch(op)
			{
				case('+'): t1.setText((n1+n2)+"");
					  break;
				case('-'): t1.setText((n1-n2)+"");
					  break;	
				case('*'): t1.setText((n1*n2)+"");
					  break;	
				case('/'): t1.setText((n1/n2)+"");
					  break;
				case('s'): t1.setText((Math.sin(n1))+"");
					  break;
				case('c'): t1.setText((Math.cos(n1))+"");
					  break;
				case('t'): t1.setText((Math.tan(n1))+"");
					  break;

			}				
		}


	}
	

	public static void main(String args[])
	{
		new Calci2();
	}
}