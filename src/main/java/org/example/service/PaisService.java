// PaisService.java - Versión corregida
package org.example.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.model.Pais;
import org.example.repository.PaisRepository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;

@Service
public class PaisService {

    private final PaisRepository paisRepo;

    public PaisService(PaisRepository paisRepo) {
        this.paisRepo = paisRepo;
    }

    public void crearPais(Pais pais) {
        paisRepo.save(pais);
    }

    public List<Pais> buscarPaises() {
        return paisRepo.findAll();
    }

    public List<Pais> importarDesdeJSON(String ruta) throws IOException {
        try (Reader reader = new InputStreamReader(new ClassPathResource(ruta).getInputStream())) {
            Type listType = new TypeToken<List<Pais>>() {}.getType();
            List<Pais> list_pais = new Gson().fromJson(reader, listType);
            return paisRepo.saveAll(list_pais);
        }
    }

    public void modificarOrganizacionPais(String idPais, String nuevaOrganizacion) {
        Pais pais = paisRepo.findById(idPais).orElse(null);
        if (pais != null) {
            pais.setOrganizacion(nuevaOrganizacion);
            paisRepo.save(pais);
            System.out.println("País actualizado: " + pais.getNome());
        } else {
            System.out.println("No se encontró el país con ID: " + idPais);
        }
    }

    public void borrarPaises() {
        paisRepo.deleteAll();
        System.out.println("Todos los países han sido eliminados");
    }

    public List<Pais> listarPaises() {
        List<Pais> lista = paisRepo.findAll();
        System.out.println("\n=== Lista de Países (" + lista.size() + ") ===");
        for (Pais p : lista) {
            System.out.println(p);
        }
        return lista;
    }
}