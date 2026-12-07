package benakka.model;

import benakka.enums.TypeSite;

public class Site {
    private String code;
    private String nom;
    private TypeSite type;

    public Site(String code, String nom, TypeSite type) {
        this.code = code;
        this.nom = nom;
        this.type = type;
    }

    // Getters
    public String getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public TypeSite getType() {
        return type;
    }
}
