package org.example;

import jakarta.xml.bind.annotation.*;

import java.util.Date;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {
    private int code;
    private double solde;
    @XmlTransient // ignore cet attribue'
    private Date dateCard;
    @XmlAttribute()
    private TypeCompte typeC;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "Compte{" +
                "code=" + code +
                ", solde=" + solde +
                ", dateCard=" + dateCard +
                ", typeC=" + typeC +
                '}';
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Date getDateCard() {
        return dateCard;
    }

    public void setDateCard(Date dateCard) {
        this.dateCard = dateCard;
    }

    public TypeCompte getTypeC() {
        return typeC;
    }

    public void setTypeC(TypeCompte typeC) {
        this.typeC = typeC;
    }

    public Compte(int code, double solde, Date dateCard, TypeCompte typeC) {
        this.code = code;
        this.solde = solde;
        this.dateCard = dateCard;
        this.typeC = typeC;
    }

    public Compte() {}
}
