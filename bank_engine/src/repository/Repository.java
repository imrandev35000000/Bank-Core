package repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import exception.BankException;
import exception.NotFoundException;
import model.Identifiable;

public class Repository<T extends Identifiable> {
    private Map<Integer, T> items = new LinkedHashMap<>();
    private String itemName;

    public Repository(String itemName){
        this.itemName = itemName;
    }

    public void add(T item) throws BankException {
        if (items.containsKey(item.getId())){
            throw new BankException(itemName + " " + item.getId() + " already exists");
        }      
        items.put(item.getId(), item);      
    }

    public T findById(int id) throws NotFoundException {
        T item = items.get(id);
        if(item == null){
            throw new NotFoundException(itemName, id);
        }
        return item;
    }

    public boolean exists(int id) {
        return items.containsKey(id);
    }

    public List<T> findAll(){
        return new ArrayList<>(items.values());
    }

    public void remove(int id) throws NotFoundException{
        if (!items.containsKey(id)) {
            throw new NotFoundException(itemName, id);
        }
        items.remove(id);
    }

    public int size() {
        return items.size();
    }
}
