package coderjava.demo.src.main.java.com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Distribuidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    private String razonSocial;
    private String region;
    private String subRegion;
    private String localidad;
    private String provincia;
    private Long codigoPostal;

    public Distribuidor () {
    }

    public Distribuidor (String razonSocial, String region, String subRegion, String localidad, String provincia, Long codigoPostal){

        this.razonSocial = razonSocial;
        this.region = region;
        this.subRegion = subRegion;
        this.localidad = localidad;
        this.provincia = provincia;
        this.codigoPostal = codigoPostal;

    }

    public void setId (Long id) {

        this.id = id;
    }

    public String getRazonSocial(){
        return razonSocial;
    }

    public void setRazonSocial (String razonSocial){
        this.razonSocial = razonSocial;
    }
    
    public String getSubRegion(){
        return subRegion;
    }

    public void setSubRegion(String subRegion) {
        this.subRegion = subRegion;
    }
    public String getRegion (){
        return region;    
    }
    public void setRegion (String region) {
        this.region = region;
    }
    public String getLocalidad () {
        return localidad;
    }
    public void setLocalidad (String localidad) {
        this.localidad = localidad;
    }
    public String getProvincia() {
        return provincia;
    }
    public void setProvincia (String provincia) {
        this.provincia = provincia;
    }
    public Long getCodigoPostal () {
        return codigoPostal;
    }
    public void setCodigoPostal (Long codigoPostal) {
        this.codigoPostal = codigoPostal;
    }
}

@Override public String toString () {
    return "distribuidor{" +
            "id" + id +
            ",razonSocial" + razonSocial +
            ",region" + region +
            ",suregion" + subRegion +
            ",localidad" + localidad +
            ",privincia" + provincia +
            "codigoPostal" + codigoPostal +
            "}";
}
