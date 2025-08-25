package cl.bja.springboot.di.factura;

import cl.bja.springboot.di.factura.models.Item;
import cl.bja.springboot.di.factura.models.Product;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;


import java.util.Arrays;
import java.util.List;

@Configuration
@PropertySource("classpath:data.properties")
public class AppConfig {
//    @Primary
    @Bean
    List<Item> itemsInvoice() {
        Product p1 = new Product("Camara Sony", 800);
        Product p2 = new Product("Bicicleta Spichulai", 1200);
        List<Item> items = Arrays.asList(new Item(p1, 2), new Item(p2, 4));
        return items;
    }

    @Bean("default")
    List<Item> itemsInvoiceOffice() {
        Product p1 = new Product("Televisor 29", 800);
        Product p2 = new Product("Notebooh negro hp", 1200);
        Product p3 = new Product("Escritorio palo", 800);
        Product p4 = new Product("Impresora 3d", 1200);
        List<Item> items = Arrays.asList(new Item(p1, 2), new Item(p2, 4), new Item(p3, 4), new Item(p4, 4));
        return items;
    }

}
