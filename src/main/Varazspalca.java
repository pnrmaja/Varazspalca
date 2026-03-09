/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

class Varazspalca {

    private String mag;
    private double hossz;
    private String anyag;
    private int toltet;

    public Varazspalca(String mag, double hossz, String anyag,int toltet) {
        this.mag = mag;
        this.hossz = hossz;
        this.anyag = anyag;
        this.toltet = toltet;
    }

    public String varazsol() {
        if (toltet > 0) {
            toltet--;
            return "Varázslat sikeres!";
        } else {
            return "Nincs több töltet.";
        }
    }

    public String getMag() {
        return mag;
    }

    public double getHossz() {
        return hossz;
    }

    public String getAnyag() {
        return anyag;
    }

    public int getToltet() {
        return toltet;
    }

    public void setToltet(int toltet) {
        this.toltet = toltet;
    }

    public String allapot() {
        return "Mag: " + mag + ", Hossz: " + hossz + ", Anyag: " + anyag + ", Töltet: " + toltet;
    }
    public boolean egyforma(Varazspalca masik) {
        return this.mag.equals(masik.mag)
                && this.hossz == masik.hossz
                && this.anyag.equals(masik.anyag);
    }
}
