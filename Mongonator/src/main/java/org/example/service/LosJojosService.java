package org.example.service;

import org.example.repository.LosJojosRepository;
import org.springframework.stereotype.Service;

@Service
public class LosJojosService {
    private LosJojosRepository losJojosRepository;

    public LosJojosService (LosJojosRepository losJojosRepository){
        this.losJojosRepository = losJojosRepository;
    }

    public LosJojos save (LosJojos losJojos){
        return losJojosRepository.save(losJojos);
    }

//    public void exportarJson(){
//        Gson gson = new gson();
//        List<LosJojos> losJojos = losJojosRepository.findAll();
//        try(FileWriter esc = new FileWriter("losJojos.json")){
//            String json = gson.toJson(losJojos);
//            esc.write(json);
//            System.out.println("creado");
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
}