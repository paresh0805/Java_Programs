import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Appliform3 extends Frame implements ActionListener, ItemListener
{
	Label l1,l2,l3,l4,l5,l6;
	TextField t1,t2;
	TextArea ta;
	Panel p3,p4,p5,p6;
	Checkbox chkAadhar ,chkPan,chkSSC, chkLeave ,chkMale, chkFemale, chkOther;
	CheckboxGroup cbg;
	Choice cmbCat;
	Button b1,b2;
	String doc="Name of the student : " , doc1="Category : " ;
	Panel p1,p2;
	Appliform3()
	{
		setLayout(new GridLayout(7,1,20,20));
		setSize(500,800);
		cbg=new CheckboxGroup();
		ta=new TextArea(30,60);
		p1=new Panel();
		p2=new Panel();
		p3=new Panel();
		p4=new Panel();
		p5=new Panel();
		p6=new Panel();
		p1.setLayout(new GridLayout(2,2,10,10));
		p2.setLayout(new GridLayout(5,1,10,10));
		p3.setLayout(new GridLayout(4,1,10,10));
		p4.setLayout(new GridLayout(1,2,10,10));
		p5.setLayout(new GridLayout(1,2,10,10));
		p6.setLayout(new GridLayout(1,2,10,10));
		
		

		l1=new Label("Enter Name:");
		t1=new TextField(30);
		t2=new TextField(30);
		l2=new Label("Enter Standard:");
		l3=new Label("Choose Documents");
		l4=new Label("Choose Gender");
		l5=new Label("Submitted Information");
		l6=new Label("Choose Category");
		
		chkAadhar=new Checkbox ("Aadhar Card");
		chkPan =new Checkbox("Pan Card");
		chkSSC =new Checkbox("SSC Marklist");
		chkLeave=new Checkbox("Leaving Certificate");
		chkMale =new Checkbox("Male",cbg,false);
		chkFemale =new Checkbox("Female",cbg,false);
		chkOther =new Checkbox("Other",cbg,false);
		cmbCat=new Choice();
		cmbCat.add("Choose Category");
		cmbCat.add("ST");
		cmbCat.add("SC");
		cmbCat.add("NT");
		cmbCat.add("OBC");
		cmbCat.add("OPEN");

		b1=new Button("Enter");
		b2=new Button("Cancel");
	
		p1.add(l1);
		p1.add(t1);
		p1.add(l2);
		p1.add(t2);
		p2.add(l3);
		p2.add(chkAadhar);
		p2.add(chkPan);
		p2.add(chkSSC);
		p2.add(chkLeave);
		p3.add(l4);
		p3.add(chkMale);
		p3.add(chkFemale);
		p3.add(chkOther);
		p4.add(l6);
		p4.add(cmbCat);
		p5.add(b1);
		p5.add(b2);
		p6.add(l5);
		p6.add(ta);
		
		b1.addActionListener(this);
		b2.addActionListener(this);
		add(p1);
		add(p2);
		add(p3);
		add(p4);
		add(p5);
		add(p6);
		cmbCat.addItemListener(this);
		


		setVisible(true);
		addWindowListener(new WindowAdapter()
		{
			public void windowClosing(WindowEvent we)
			{
				setVisible(false);
			}
		});
		
	}
	
	public void actionPerformed(ActionEvent ae)
	{
		
		if(ae.getSource()==b1)
		{
			doc="Name of the student : ";
			doc+=(t1.getText());
			doc+=("\nStandard of the student :"+ t2.getText()+"\nDocuments submitted \n");
			if(chkAadhar.getState()== true)
			{
				doc+=" Aadhar Card ";
			}
			if(chkPan.getState()== true)
			{
				doc+=" Pan Card ";
			}
			 if(chkSSC.getState()== true)
			{
				doc+=" SSC Marklist ";
			}
			 if(chkLeave.getState()== true)
			{
				doc+=" Leaving Certificate ";
			}
			 
			doc+="\nGender :";
			if(chkMale.getState()==true)
			{
				doc+=" Male ";
			}
			else if(chkFemale.getState()==true)
			{
				doc+=" Female ";
			}
			else if(chkOther.getState()==true)
			{
				doc+=" Other ";
			}
 			
			ta.setText(doc+"\n"+doc1);

		}
			
			else if (ae.getSource()==b2){
			l5.setText("Submitted Documents :");
			t1.setText("");
			t2.setText("");
			chkAadhar.setState(false);
			chkPan.setState(false);
			chkSSC.setState(false);
			chkLeave.setState(false);
			chkMale.setState(false);
			chkFemale.setState(false);	
			doc1="";
			doc="";
			ta.setText("");
			}
			
	}
	public void itemStateChanged(ItemEvent ie)
			{
				doc1 =doc+"\nCategory : "+cmbCat.getSelectedItem().toString() ;	
				ta.setText(doc+doc1);
			}
						
	

	public static void main(String args[])
	{
		new Appliform3();
	}
}		
