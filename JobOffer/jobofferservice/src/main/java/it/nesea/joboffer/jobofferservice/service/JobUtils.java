package it.nesea.joboffer.jobofferservice.service;

public class JobUtils{

    public static Priorita transformerPriorita(String prioritaStringa){
        Priorita priorita = null;

        if(Priorita.A.getDescrizione().equals(prioritaStringa)){
            priorita = Priorita.A;
        }else if(Priorita.B.getDescrizione().equals(prioritaStringa)){
            priorita = Priorita.B;
        }else if(Priorita.C.getDescrizione().equals((prioritaStringa))){
            priorita = Priorita.C;
        }
        return  priorita;
    }
}
