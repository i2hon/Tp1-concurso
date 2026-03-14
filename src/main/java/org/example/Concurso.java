package org.example;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Concurso {
    private LocalDate fechaEscripcion;
    private LocalDate fechaFinEscripcion;
    private List<Participante> concursantes;

    public Concurso(LocalDate fechaEscripcion,LocalDate fechaFinEscripcion) throws Exception {

        this.validarFechaInscripcion(fechaEscripcion,fechaFinEscripcion);
        this.fechaEscripcion = fechaEscripcion;
        this.fechaFinEscripcion = fechaFinEscripcion;
        this.concursantes = new ArrayList<>();
    }

    public void validarFechaInscripcion(LocalDate fechaEscripcion,LocalDate fechaFinEscripcion) throws Exception {
        if(fechaEscripcion.isAfter(fechaFinEscripcion)){
            throw new Exception("Fecha de inscripcion es invalida");
        }
    }
    public void mostrarPartisipante(){
        for(Participante p : concursantes){
            System.out.println(p);
        }
    }

    public void registrarConcursante(Participante concursante){
        LocalDate hoy = LocalDate.now();
        if(hoy.isBefore(fechaEscripcion)|| hoy.isAfter((fechaFinEscripcion))){
            throw new IllegalStateException("El concurso está cerrado");
        }
        if(!concursantes.contains(concursante)){
            if(hoy.isEqual(fechaEscripcion)){
                concursante.sumarPuntuacion(10);
            }
            this.concursantes.add(concursante);
        }
        else{
            throw new IllegalStateException("El concursante ya esta registrado");
        }
    }
    public List<Participante> getConcursantes(){
        return concursantes;
    }
}

