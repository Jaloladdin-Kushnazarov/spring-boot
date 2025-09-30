package org.example.spbootpr1.servise;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.spbootpr1.entity.*;
import org.example.spbootpr1.repository.CustomerRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class SeedService {
    private final CustomerRepo customerRepo;
    private final ProductRepository productRepository;

    @Transactional
    public void seed() {
        // 1) Product yaratamiz (shared reference, CASCADE yo‘q!)
        Product laptop = new Product();
        laptop.setSku("LAPTOP-001");
        laptop.setTitle("MacBook Pro");
        laptop.setPrice(BigDecimal.valueOf(2500));

        productRepository.save(laptop); // alohida saqlash kerak, chunki CASCADE YO‘Q

        // 2) Customer yaratamiz
        Customer c = new Customer();
        c.setName("Jaloladdin Kushnazarov");
        c.setEmail("ali@example.com");
        c.setAdress(new Adress("Tashkent", "Navoi 1"));

        // 3) Order yaratamiz
        Order order = new Order();
        c.addOrder(order); // helper → order.setCustomer(c)

        // 4) OrderItem yaratamiz
        OrderItem item = new OrderItem();
        item.setProduct(laptop); // shared reference
        item.setQuantity(3);
        item.setPrice(laptop.getPrice());

        order.addItem(item); // helper → item.setOrder(order)

        // 5) Persist qilish
        customerRepo.save(c); // Cascade → Order va OrderItem ham INSERT bo‘ladi
    }

    @Transactional
    public void addAndRemoveItem() {
        Customer c = customerRepo.findByEmail("ali@example.com");
        Order order = c.getOrders().get(0);

        // 1) Yangi product qo‘shamiz
        Product mouse = new Product();
        mouse.setSku("MOUSE-001");
        mouse.setTitle("Magic Mouse");
        mouse.setPrice(BigDecimal.valueOf(120));
        productRepository.save(mouse);

        // 2) Yangi item qo‘shamiz
        OrderItem item2 = new OrderItem();
        item2.setProduct(mouse);
        item2.setQuantity(2);
        item2.setPrice(mouse.getPrice());
        order.addItem(item2); // helper

        // 3) Eski itemni o‘chiramiz
        OrderItem firstItem = order.getOrderItems().get(0);
        order.removeItem(firstItem); // orphanRemoval → DELETE
        // → DELETE FROM order_items WHERE id=?
    }

    @Transactional
    public void deleteCustomer() {
        Customer c = customerRepo.findByEmail(("ali@example.com"));
        customerRepo.delete(c);
    }


    @Transactional
    public void testRemove() {
        Customer c = customerRepo.findByEmail("ali@example.com");
        Order order = c.getOrders().get(0);

       c.removeOrder(order);


    }
}
