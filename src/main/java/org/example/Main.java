package org.example;
import java.time.LocalDate;
import com.sun.xml.internal.ws.wsdl.writer.document.Part;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception, IllegalStateException {
        Participante par1 = new Participante("Pablo","Vidal",1231);
        Participante par2 = new Participante("Alex","Pascal",3123);
        Concurso pasarela = new Concurso(LocalDate.of(2026, 3, 13),LocalDate.of(2026, 3, 31));
        try{
            pasarela.registrarConcursante(par1);
            pasarela.registrarConcursante(par2);
        }
        catch (Exception e){
            System.out.println("error: " + e.getMessage());
        }
        pasarela.mostrarPartisipante();
    }
}