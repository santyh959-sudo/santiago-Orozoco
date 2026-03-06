import java.util.Scanner;

public class metodos {
    Scanner sc = new Scanner(System.in);
    public obj7[][] llenarMat (obj7[][] m)
    {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                obj7 o = new obj7();
                System.out.print("Ingrese nombre del estudiante: ");
                o.setNombre(sc.next());
                System.out.print("ingrese apellido: ");
                o.setApellido(sc.next());
                System.out.print("Ingrese carnet: ");
                o.setCarnet(sc.nextInt());
                System.out.print("Ingrese semestre: ");
                o.setSemestre(sc.nextInt());
                System.out.print("Ingrese su promedio: ");
                o.setPromedio(sc.nextDouble());
                System.out.print("Ingrese su grupo: ");
                o.setGrupo(sc.next());
                

                m[i][j] = o;
            }
        }
        return m;
    }

    public obj7[][] ordenar (obj7[][] m)
    {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
               
                for (int j2 = 0; j2 < m.length; j2++) {
                    for (int k = 0; k < m.length; k++) {
                        if (m[i][j].getPromedio() < m[j2][k].getPromedio()) {
                            obj7 temp = m[i][j];
                            m[i][j] = m[j2][k];
                            m[j2][k] = temp;
                        }
                    }
                }
            }
        }
        return m;
    }
    
    public void mostrarMat (obj7[][] m)
    {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m.length; j++) {
                System.out.println("estudiante: " + m[i][j].getNombre()+ " - " + m[i][j].getApellido() + " Grupo " + m[i][j].getGrupo());
                System.out.println("Carnet: " + m[i][j].getCarnet());
                System.out.println("semestre: " + m[i][j].getSemestre());
                System.out.println("Promedio: " + m[i][j].getPromedio());
            }
        }
    }
}
