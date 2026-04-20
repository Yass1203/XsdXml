package org.example;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.File;
import java.util.Date;

public class TestSerialisationXML {
    public static void main (String[] args) throws JAXBException {
        JAXBContext jaxbContext= JAXBContext.newInstance(Banque.class);

        //Compte compte= new Compte(1, 4500, new Date() , TypeCompte.COURANT);
        // sérialiser le contenu de compte dans un fichier XML, créer un marshaller

        Banque banque= new Banque();
        banque.comptes.add(new Compte(1, 4500, new Date() , TypeCompte.COURANT));
        banque.comptes.add(new Compte(2, 5000, new Date() , TypeCompte.EPARGNE));
        banque.comptes.add(new Compte(3, 5000, new Date() , TypeCompte.COURANT));

        Marshaller marshaller= jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.marshal(banque, new File("test1.xml"));




    }
}
