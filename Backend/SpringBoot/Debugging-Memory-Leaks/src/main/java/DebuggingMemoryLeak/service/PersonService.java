package DebuggingMemoryLeak.service;

import DebuggingMemoryLeak.model.Person;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {

    List<Person> personList = new ArrayList<>();

    public void createPerson(String name, byte[] image){
        personList.add(new Person(name, image));
    }

    public Person getPersonPhoto(int id){
        System.out.println(personList.size());
        return personList.stream().filter(person -> person.getId() == id).findFirst().orElse(null);
    }

    public void deleteAllRecords(){
        personList.clear();
    }
}
