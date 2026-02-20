package org.example;

import org.example.model.LosJojos;
import org.example.model.Personaxe;
import org.example.model.Saga;
import org.example.service.ConexionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class Secuencia {

    @Autowired
    private ConexionService conexionService;

    public void executar() {

        ArrayList<Personaxe> ps = new ArrayList<>();

        Personaxe p1 = new Personaxe();
        p1.setNome("Giorno Giovanna");
        p1.setStand("Gold Experience");
        ps.add(p1);

        Personaxe p2 = new Personaxe();
        p2.setNome("Bruno Bucciarati");
        p2.setStand("Sticky Fingers");
        ps.add(p2);

        Personaxe p3 = new Personaxe();
        p3.setNome("Guido Mista");
        p3.setStand("Sex Pistols");
        ps.add(p3);

        Saga saga = new Saga();
        saga.setTitulo("Vento Aureo");
        saga.setParte(5);
        saga.setAmbientacion("Italia");
        saga.setAnoinicio(2001);
        saga.setPersonaxes(ps);

        saga = conexionService.crearSaga(saga);
        System.out.println("✅ Vento Aureo creado en PostgreSQL");

        Saga saga2 = conexionService.SagaPorID(2L);

        if (saga2 != null) {
            conexionService.guardarSagaEnMongo(saga2);
            System.out.println("✅ Saga ID=2 guardada en MongoDB");
        }

        Saga sagaC = conexionService.SagaPorTitulo("Stardust Crusaders");

        if (sagaC != null) {
            conexionService.guardarSagaEnMongo(sagaC);
            System.out.println("✅ Stardust Crusaders guardada en MongoDB");
        }


        List<Saga> sagas = conexionService.buscarSagas();
        System.out.println("✅ " + sagas.size() + " sagas obtenidas de PostgreSQL");

        for (Saga s : sagas) {
            conexionService.guardarSagaEnMongo(s);
        }
        System.out.println("✅ Todas las sagas guardadas en MongoDB");

        LosJojos losjojos = new LosJojos();
        losjojos.setSagas(sagas);
        conexionService.guardarLosJojosEnMongo(losjojos);
        System.out.println("✅ LosJojos creado en MongoDB");

        conexionService.exportarJsonMongo();
        System.out.println("✅ JSON exportado");

        conexionService.borrarTodoMongo();
        System.out.println("✅ Datos borrados de MongoDB");

        if (saga != null && saga.getId() != null) {
            conexionService.borrarSaga(saga.getId());
            System.out.println("✅ Vento Aureo borrado de PostgreSQL");
        }

        System.out.println("🎉 SECUENCIA COMPLETADA");
    }
}