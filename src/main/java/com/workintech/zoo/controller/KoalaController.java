package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Koala;
import com.workintech.zoo.exceptions.ZooException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/koalas")
public class KoalaController {

    private Map<Integer, Koala> koalas;

    @PostConstruct
    public void init() {
        koalas = new HashMap<>();
    }

    // [GET]/workintech/koalas => tüm koala listini dönmeli.
    @GetMapping
    public List<Koala> findAll() {
        return new ArrayList<>(koalas.values());
    }

    // [GET]/workintech/koalas/{id} => İlgili id deki koala objesini dönmeli.
    @GetMapping("/{id}")
    public Koala find(@PathVariable int id) {
        if (!koalas.containsKey(id)) {
            // Görev 3: İlgili id yoksa ZooException throw etmeli.
            throw new ZooException("Koala with given id is not exist: " + id, HttpStatus.NOT_FOUND);
        }
        return koalas.get(id);
    }

    // [POST]/workintech/koalas => Bir adet koala objesini koala listesine ekler.
    @PostMapping
    public Koala save(@RequestBody Koala koala) {
        if (koalas.containsKey(koala.getId())) {
            throw new ZooException("Koala with given id already exists: " + koala.getId(), HttpStatus.BAD_REQUEST);
        }
        koalas.put(koala.getId(), koala);
        return koala;
    }

    // [PUT]/workintech/koalas/{id} => İlgili id deki koala objesini günceller.
    @PutMapping("/{id}")
    public Koala update(@PathVariable int id, @RequestBody Koala koala) {
        if (!koalas.containsKey(id)) {
            throw new ZooException("Koala not found for update with id: " + id, HttpStatus.NOT_FOUND);
        }
        koala.setId(id); // URL'deki id'nin objeye set edildiğinden emin oluyoruz.
        koalas.put(id, koala);
        return koala;
    }

    // [DELETE]/workintech/koalas/{id} => İlgili id deki koala objesini siler.
    @DeleteMapping("/{id}")
    public Koala delete(@PathVariable int id) {
        if (!koalas.containsKey(id)) {
            throw new ZooException("Koala not found for delete with id: " + id, HttpStatus.NOT_FOUND);
        }
        return koalas.remove(id);
    }
}