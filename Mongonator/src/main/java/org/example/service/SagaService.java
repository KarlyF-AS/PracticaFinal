package org.example.service;

import org.example.model.Saga;
import org.example.repository.SagaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SagaService {

    @Autowired
    private SagaRepository sagaRepository;

    public List<Saga> findAll() {
        return sagaRepository.findAll();
    }
    public Optional<Saga> findById(Long id) {
        return sagaRepository.findById(id);
    }
    public Saga save(Saga saga) {
        return sagaRepository.save(saga);
    }

    public List<Saga> saveAll(List<Saga> sagas){
        return sagaRepository.saveAll(sagas);
    }
    public void deleteAll(){
        sagaRepository.deleteAll();
    }

//    public void exportarJson() {
//        Gson gson = new Gson();
//        List<Saga> sagas = sagaRepository.findAll();
//        try(FileWriter esc = new FileWriter("sagas.json")){
//            String json = gson.toJson(sagas);
//            esc.write(json);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
}

