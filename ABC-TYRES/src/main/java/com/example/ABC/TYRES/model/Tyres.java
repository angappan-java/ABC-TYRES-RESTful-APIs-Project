package com.example.ABC.TYRES.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Tyres_Detail")
public class Tyres {
    
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Tyres_Id;
	@Column(name="Tyres_Size")
	private String Size;
	@Column(name="Tyres_Type")
	private String Type;
	@Column(name="tyres_Price")
	private double Price;
	@Column(name="Manufacture_Date")
	private String Mdate;
	@Column(name="Warrenty_Year")
	private int Wyears;
	
	public Tyres() {
		
	}
	public Tyres(String Size, String Type, double Price, String Mdate, int Wyears) {
		super();
		this.Size = Size;
		this.Type = Type;
		this.Price = Price;
		this.Mdate = Mdate;
		this.Wyears = Wyears;
	}
	
	public int getTyres_Id() {
		return Tyres_Id;
	}
	public void setTyres_Id(int Tyres_Id) {
		this.Tyres_Id = Tyres_Id;
	}
	public String getSize() {
		return Size;
	}
	public void setSize(String Size) {
		this.Size = Size;
	}
	public String getType() {
		return Type;
	}
	public void setType(String Type) {
		this.Type = Type;
	}
	public double getPrice() {
		return Price;
	}
	public void setPrice(double Price) {
		this.Price = Price;
	}
	public String getMdate() {
		return Mdate;
	}
	public void setMdate(String Mdate) {
		this.Mdate = Mdate;
	}
	public int getWyears() {
		return Wyears;
	}
	public void setWyears(int Wyears) {
		this.Wyears = Wyears;
	}
	
	
	@Override
	public String toString() {
		return "Tyres [Tyres_Id=" + Tyres_Id + ", Size=" + Size + ", Type=" + Type + ", Price=" + Price + ", Mdate="
				+ Mdate + ", Wyears=" + Wyears + "]";
	}
	
	
}
