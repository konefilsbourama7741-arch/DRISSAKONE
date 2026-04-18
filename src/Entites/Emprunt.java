package Entites;
import java.util.Date;
public class Emprunt {
    private Date dateEmprunt;
    private livre livre;
    private String lecteur;
    private int delai;
    private int nblivre;

    public Date getDateEmprunt() {
        return dateEmprunt;
    }

    public void setDateEmprunt(Date dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public Entites.livre getLivre() {
        return livre;
    }

    public void setLivre(Entites.livre livre) {
        this.livre = livre;
    }

    public String getLecteur() {
        return lecteur;
    }

    public void setLecteur(String lecteur) {
        this.lecteur = lecteur;
    }

    public int getDelai() {
        return delai;
    }

    public void setDelai(int delai) {
        this.delai = delai;
    }

    public int getNblivre() {
        return nblivre;
    }

    public void setNblivre(int nblivre) {
        this.nblivre = nblivre;
    }

    public Emprunt(Date dateEmprunt, Entites.livre livre, String lecteur, int delai, int nblivre) {
        this.dateEmprunt = dateEmprunt;
        this.livre = livre;
        this.lecteur = lecteur;
        this.delai = delai;
        this.nblivre = nblivre;
    }
}
