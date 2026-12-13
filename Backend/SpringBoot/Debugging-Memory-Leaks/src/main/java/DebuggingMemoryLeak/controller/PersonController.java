package DebuggingMemoryLeak.controller;

import DebuggingMemoryLeak.model.Person;
import DebuggingMemoryLeak.service.PersonService;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService){
        this.personService = personService;
    }

    @PostMapping("/person")
    public ResponseEntity<Void> createPerson(@RequestParam("name") String name, @RequestParam("file") MultipartFile file){

        try {
            byte[] imageBytes = file.getBytes();
            personService.createPerson(name, imageBytes);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/person/{id}")
    public ResponseEntity<byte[]> getPersonPhoto(@PathVariable("id") int id){
        Person person = personService.getPersonPhoto(id);
        byte[] photo = person.getPhoto();

        return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(photo);
    }

    @DeleteMapping("/person")
    public ResponseEntity<Void> deleteReferences(){
        personService.deleteAllRecords();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
