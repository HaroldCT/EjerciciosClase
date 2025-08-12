package Control;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Control {
    
    private HashMap <String, List<String>> cursos = new HashMap<>();

    public void agregarCursos(String codigoEst, String nombreCurso){
        List<String> listaCursos = cursos.get(codigoEst);
        if (listaCursos == null) {
            listaCursos = new ArrayList<>();
            cursos.put(codigoEst, listaCursos);
        }
        listaCursos.add(nombreCurso);
    }
    public String eliminarCurso(String codigoEst, String cursoEliminar){
        List<String> listaCursos = cursos.get(codigoEst);
        if (listaCursos.contains(cursoEliminar)) {
            listaCursos.remove(cursoEliminar);
            return "Curso eliminado";
        }else{
            return "No hay cursos de este estudiante";
        }
    }
    public String mostrarCursos(String codigoEstudiante){
        List<String> listaCursos = cursos.get(codigoEstudiante);
        if (listaCursos == null || listaCursos.isEmpty()) {
            return "No hay cursos para este estudiante.";
        }
        return String.join(", ", listaCursos);
    }
}