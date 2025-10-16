package edu.cibertec.repository.impl;

import javax.print.Doc;

import org.springframework.stereotype.Repository;

import edu.cibertec.repository.Documento;

@Repository
public class DocumentoExcel implements Documento {
    @Override
    public String imprimir() {
        return "Imprimiendo documento de Excel";
    }
}
