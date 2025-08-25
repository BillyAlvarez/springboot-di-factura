package cl.bja.springboot.di.factura.models;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Invoice {

    @Autowired
    private Client client;
    @Value("${invoice.description}")
    private String description;

    @Autowired
    @Qualifier("default")
    private List<Item> items;


    public Invoice(){
        System.out.println("creando el componente factura " );
        System.out.println("client = " + client);
        System.out.println("description = " + description);
    }
    @PostConstruct
    public void init(){
        System.out.println("creando el componente factura " );
        client.setName(client.getName().concat(" xxxxx "));
        description = description.concat("xxxxx").concat("del cliente ").concat(client.getName());
    }

    @PreDestroy
    public void destroy(){
        System.out.println("eliminando el componente factura " );
    }


    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public int getTotal(){
        return items.stream().mapToInt(Item::getImporte).sum();
    }
}
