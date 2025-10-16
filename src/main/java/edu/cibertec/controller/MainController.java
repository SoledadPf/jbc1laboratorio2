package edu.cibertec.controller;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import edu.cibertec.config.AppConfig;
import edu.cibertec.entity.HolaMundoEntity;
import edu.cibertec.service.ImpresoraServicePorConstructor;
import edu.cibertec.service.ImpresoraServicePorPropiedad;

public class MainController {

    public static void main(String[] args) {

        System.out.println("Enunciado de Laboratorio N° 2 - Valery Massiel Poma Flores");

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        HolaMundoEntity holaMundo = context.getBean("holaMundoEntity",HolaMundoEntity.class);
        holaMundo.setNombre("Juan Perez");
        System.out.println("Hola Mundo " + holaMundo.getNombre());

        HolaMundoEntity holaMundo2 = context.getBean("holaMundoEntity",HolaMundoEntity.class);
        System.out.println("Hola Mundo " + holaMundo2.getNombre());

        System.out.println("Prueba de Inyeccion de dependencias por atributo");
        ImpresoraServicePorPropiedad impresoraService = context.getBean(ImpresoraServicePorPropiedad.class);
        impresoraService.imprimirDocumento();

        System.out.println("Prueba de Inyeccion de dependencias por constructor");
        edu.cibertec.service.ImpresoraServicePorConstructor impresoraService2 = context.getBean(ImpresoraServicePorConstructor.class);
        impresoraService2.imprimirDocumento();

        System.out.println("Configuracion con XML");
        ApplicationContext contextXml = new ClassPathXmlApplicationContext("AppConfig.xml");

        ImpresoraServicePorConstructor impresoraServiceXml = contextXml.getBean(ImpresoraServicePorConstructor.class);
        impresoraServiceXml.imprimirDocumento();
        ImpresoraServicePorPropiedad impresoraServiceXml2 = contextXml.getBean(ImpresoraServicePorPropiedad.class);
        impresoraServiceXml2.imprimirDocumento();

        // Beans personalizados
        System.out.println("Beans personalizados");
        HolaMundoEntity holaMundoFinal = context.getBean("holaMundoFinal", HolaMundoEntity.class);
        System.out.println("Hola Mundo " + holaMundoFinal.getNombre());
    }

}
