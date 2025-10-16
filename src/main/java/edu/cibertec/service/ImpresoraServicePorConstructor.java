package edu.cibertec.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import edu.cibertec.repository.Documento;

@Service
public class ImpresoraServicePorConstructor {
    private Documento documento;

    public ImpresoraServicePorConstructor() {
    }

    @Autowired
    public ImpresoraServicePorConstructor(@Qualifier("documentoExcel") Documento documento) {
        this.documento = documento;
    }

    public void imprimirDocumento() {
        System.out.println(documento.imprimir());
    }
}
