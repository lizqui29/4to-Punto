/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
/**
 *
 * @author Miguel
 */
public class Materia {
    String codMat;
    String nomMat;
    int numGrupos;
    GrupoMateria[] grupos = new GrupoMateria[numGrupos];

    public Materia(String codMat, String nomMat, int numGrupos) {
        this.codMat = codMat;
        this.nomMat = nomMat;
        this.numGrupos = numGrupos;
    }
    
    public String getCodMat() {
        return codMat;
    }

    public String getNomMat() {
        return nomMat;
    }

    public int getNumGrupos() {
        return numGrupos;
    }

    public void setCodMat(String codMat) {
        this.codMat = codMat;
    }

    public void setNomMat(String nomMat) {
        this.nomMat = nomMat;
    }
    
}
