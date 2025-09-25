/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Miguel
 */
public class GrupoMateria {

    int codGrupo;
    String profesor;
    double promGrupo;
    int numEstudiantes;
    int ganaron;

    public GrupoMateria(int codGrupo, String profesor, double promGrupo, int numEstudiantes, int ganaron) {
        this.codGrupo = codGrupo;
        this.profesor = profesor;
        this.promGrupo = promGrupo;
        this.numEstudiantes = numEstudiantes;
        this.ganaron = ganaron;
    }
   

    public int getCodGrupo() {
        return codGrupo;
    }

    public String getProfesor() {
        return profesor;
    }

    public double getPromGrupo() {
        return promGrupo;
    }

    public int getNumEstudiantes() {
        return numEstudiantes;
    }

    public int getGanaron() {
        return ganaron;
    }

    public void setCodGrupo(int codGrupo) {
        this.codGrupo = codGrupo;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    public void setPromGrupo(double promGrupo) {
        this.promGrupo = promGrupo;
    }

    public void setNumEstudiantes(int numEstudiantes) {
        this.numEstudiantes = numEstudiantes;
    }

    public void setGanaron(int ganaron) {
        this.ganaron = ganaron;
    }

    public float porcentajeQuePerdio() {
        int perdieron = numEstudiantes - ganaron;
        if (numEstudiantes == 0) {
            return 0;
        } else {
            return (perdieron * 100f) / numEstudiantes;
        }
    }


}
