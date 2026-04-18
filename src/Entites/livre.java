package Entites;

public class livre {
    private String titre;
    private String auteur;
    private String isbn;

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }




    public livre(String titre) {
        this.titre = titre;

    }

    public String getAuteur() {
        return auteur;
    }


    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }


}
