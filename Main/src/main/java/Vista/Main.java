/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Vista;

import Modelo.Materia;
import Modelo.GrupoMateria;
import javax.swing.JOptionPane;

/**
 *
 * @author Miguel
 */

public class Main {

    public static Materia[] materias = new Materia[1];
    public static GrupoMateria[] grupos = new GrupoMateria[1];

    public static void main(String[] args) {

        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "Menu\n"
                    + "1. Crear materia y grupos \n"
                    + "2. Obtener reporte \n"
                    + "3. Porcentaje de perdida en un grupo \n"
                    + "4. Buscar grupo \n"
                    + "5. Obtener mayor promedio de grupo \n"
                    + "6. Modificar profesor \n"
                    + "7. Salir\n"
                    + "\nElija una opcion"
            ));

            switch (opcion) {
                case 1:
                    crearMateria();
                    break;
                case 2:
                    obtenerReporte();
                    break;
                case 3:
                    obtenerPorcentaje();
                    break;
                case 4:
                    buscarGrupo();
                    break;
                case 5:
                    obtenerPromedio();
                    break;
                case 6:
                    modificarProfesor();
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "Saliendo de la aplicacion");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida");
                    break;

            }

        } while (opcion != 7);
    }

    public static void crearMateria() {
        String codMat;
        String nomMat;
        int numGrupos = 0;
        for (int indice = 0; indice < materias.length; indice++) {
            codMat = JOptionPane.showInputDialog("Ingrese el codigo de la materia (Texto de 3 a 5 caracteres): ");
            int validacionMat = codMat.length();
            nomMat = JOptionPane.showInputDialog("Ingrese el nombre de la materia: ");
            try {
                numGrupos = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de grupos (Numero del 1 al 12): "));
                grupos = new GrupoMateria[numGrupos];
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero entero");
            }
            if (validacionMat >= 3 && validacionMat <= 5 && nomMat != null && numGrupos >= 1 && numGrupos <= 12) {
                materias[indice] = new Materia(codMat, nomMat, numGrupos);
                JOptionPane.showMessageDialog(null, "La materia se ha creado con exito");
            } else {
                JOptionPane.showMessageDialog(null, "Error: Algun dato ingresado no es valido");
            }
            
        }
        for (int i = 0; i < grupos.length; i++) {
            int codGrupo;
            String profesor;
            double promGrupo;
            int numEstudiantes;
            int ganaron;
            codGrupo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo de grupo (De 0 a 60): "));
            profesor = JOptionPane.showInputDialog("Ingese el nombre del profesor: ");
            promGrupo = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el promedio del grupo (De 0.0 a 5.0): "));
            numEstudiantes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de estudiantes (Maximo 20): "));
            ganaron = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de estudiantes que ganaron: "));
                if(codGrupo >= 1 && codGrupo <= 60 && profesor != null && promGrupo >= 0 && promGrupo <= 5 && ganaron > 0 && ganaron <= numEstudiantes){
                    grupos[i] = new GrupoMateria(codGrupo, profesor, promGrupo, numEstudiantes, ganaron);
                    JOptionPane.showMessageDialog(null, "El grupo se ha creado con exito");
            
            }else{
                JOptionPane.showMessageDialog(null, "Error: No se ha podido crear el grupo, revise los datos");
                
                }

        
        

    }}
    
    public static void obtenerReporte(){
        String lista = "";
        
        for (int j = 0; j < materias.length; j++) {
        lista += "Grupos registrados: \n Materia: "+ materias[j].getNomMat() 
                + ", Codigo de la Materia: " + materias[j].getCodMat()
                + ", Numero de Grupos: " + materias[j].getNumGrupos() + "\n";          
            }
        
        
        for (int i = 0; i < grupos.length; i++) {
            
            if (grupos[i] != null) {
                lista += "Grupo " +i+ ": " + "Codigo de Grupo: " + grupos[i].getCodGrupo()
                        + ", Nombre del profesor: " + grupos[i].getProfesor()
                        + ", Promedio del Grupo: " + grupos[i].getPromGrupo()
                        + ", Numero de Estudiantes: " + grupos[i].getNumEstudiantes() 
                        + ", Ganaron: " + grupos[i].getGanaron()    +"\n";

            }else{
                JOptionPane.showMessageDialog(null, "Error: No se pudo realizar el reporte");
            
            }
        }

        JOptionPane.showMessageDialog(null, lista);

    }
    
    public static void obtenerPorcentaje(){
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero del grupo: "));
        
         if (numero >= 0 && numero < grupos.length) {
        } else {
            JOptionPane.showMessageDialog(null, "Número inválido. Debe estar entre 0 y " + (grupos.length - 1));
        }

        String mensaje = "Porcentaje que perdio el grupo " + numero + ": " + grupos[numero].porcentajeQuePerdio()+"%";
        JOptionPane.showMessageDialog(null, mensaje);


}
    public static void buscarGrupo(){
       int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número del grupo: "));
        if (numero >= 0 && numero < grupos.length) {
            GrupoMateria seleccionado = grupos[numero];

            JOptionPane.showMessageDialog(null,
                        " - Codigo de Grupo: " + seleccionado.getCodGrupo()
                        + ", Nombre del profesor: " + seleccionado.getProfesor()
                        + ", Promedio del Grupo: " + seleccionado.getPromGrupo()
                        + ", Numero de Estudiantes: " + seleccionado.getNumEstudiantes() 
                        + ", Ganaron: " + seleccionado.getGanaron()    +"\n");
}       else {
            JOptionPane.showMessageDialog(null, "Numero invalido");
            }

}
    
    public static void obtenerPromedio(){
    double mayor = 0;
    String mensaje = "";
        for (int i = 0; i < grupos.length; i++) {
            if (grupos[i].getPromGrupo() > mayor) {
                mayor = grupos[i].getPromGrupo();
                mensaje = "El mayor promedio es del grupo: "+ i + ", con un promedio de: ";
            }
        }
        JOptionPane.showMessageDialog(null, mensaje + mayor);
}
 
    public static void modificarProfesor(){
    int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero del grupo: "));
    String otroProfesor = JOptionPane.showInputDialog("Ingrese el nombre del nuevo profesor: ");
    grupos[numero].setProfesor(otroProfesor);
    JOptionPane.showMessageDialog(null, "Profesor modificado con éxito!");
}

    }
    
