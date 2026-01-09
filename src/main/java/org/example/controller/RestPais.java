package org.example.controller;

import org.example.model.Pais;
import org.example.service.PaisService;

import java.util.List;

@RestController
@RequestMapping(RestPais.MAPPING)
public class RestPais {
    public static final String MAPPING = "/mongodb/pais";

    @Autowired
    private PaisService paisService;

    //CREAR
    @PostMapping
    public Pais createPais(@RequestBody Pais pais){
        return paisService.save(pais);
    }
    //lEER TODOS
    @GetMapping
    public List<Pais> getAllPaises(){
        return paisService.findAll();
    }
    //LEER UNO
    @GetMapping("/{id}")
    public Pais getPaisById(@PathVariable String id){
        return paisService.findById(id);
    }
    @PutMapping("/{id}")

}
