package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.InhousePartRepository;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepo;
    private final InhousePartRepository inhouseRepo;
    private final OutsourcedPartRepository outsourcedRepo;
    private final ProductRepository productRepo;

    public BootStrapData(PartRepository partRepo,
                         InhousePartRepository inhouseRepo,
                         OutsourcedPartRepository outsourcedRepo,
                         ProductRepository productRepo) {
        this.partRepo = partRepo;
        this.inhouseRepo = inhouseRepo;
        this.outsourcedRepo = outsourcedRepo;
        this.productRepo = productRepo;
    }

    @Override
    public void run(String... args) {

        // 1) Ensure the 5 parts exist (create only if parts table is empty)
        if (partRepo.count() == 0) {
            InhousePart cpu = new InhousePart();
            cpu.setName("Ryzen 5 CPU");
            cpu.setPrice(129.99);
            cpu.setInv(10);
            cpu.setMinInv(2);
            cpu.setMaxInv(20);
            inhouseRepo.save(cpu);

            InhousePart ram = new InhousePart();
            ram.setName("16GB DDR4 RAM");
            ram.setPrice(39.99);
            ram.setInv(25);
            ram.setMinInv(5);
            ram.setMaxInv(50);
            inhouseRepo.save(ram);

            OutsourcedPart ssd = new OutsourcedPart();
            ssd.setName("512GB NVMe SSD");
            ssd.setPrice(49.99);
            ssd.setInv(15);
            ssd.setMinInv(3);
            ssd.setMaxInv(40);
            outsourcedRepo.save(ssd);

            OutsourcedPart psu = new OutsourcedPart();
            psu.setName("500W Power Supply");
            psu.setPrice(44.99);
            psu.setInv(12);
            psu.setMinInv(2);
            psu.setMaxInv(30);
            outsourcedRepo.save(psu);

            InhousePart fan = new InhousePart();
            fan.setName("120mm Case Fan");
            fan.setPrice(7.99);
            fan.setInv(40);
            fan.setMinInv(10);
            fan.setMaxInv(100);
            inhouseRepo.save(fan);
        }

        // Load parts by name (whether we just created them or they already existed)
        Map<String, Part> byName = new HashMap<>();
        partRepo.findAll().forEach(p -> byName.put(p.getName(), p));

        Part cpu = byName.get("Ryzen 5 CPU");
        Part ram = byName.get("16GB DDR4 RAM");
        Part ssd = byName.get("512GB NVMe SSD");
        Part psu = byName.get("500W Power Supply");
        Part fan = byName.get("120mm Case Fan");

        // 2) Seed products ONLY if none exist (works even if parts already exist)
        if (productRepo.count() == 0) {
            // Product 1
            Product p1 = new Product();
            p1.setName("Starter PC");
            p1.setPrice(399.99);
            p1.setInv(5);
            Set<Part> p1parts = new HashSet<>();
            p1parts.add(cpu);
            p1parts.add(ram);
            p1parts.add(ssd);
            p1.setParts(p1parts);
            productRepo.save(p1);

            // Product 2
            Product p2 = new Product();
            p2.setName("Office PC");
            p2.setPrice(499.99);
            p2.setInv(3);
            Set<Part> p2parts = new HashSet<>();
            p2parts.add(cpu);
            p2parts.add(ram);
            p2parts.add(ssd);
            p2parts.add(psu);
            p2.setParts(p2parts);
            productRepo.save(p2);

            // Product 3
            Product p3 = new Product();
            p3.setName("Silent PC");
            p3.setPrice(549.99);
            p3.setInv(4);
            Set<Part> p3parts = new HashSet<>();
            p3parts.add(cpu);
            p3parts.add(ram);
            p3parts.add(ssd);
            p3parts.add(psu);
            p3parts.add(fan); // regular fan instead of multi-pack
            p3.setParts(p3parts);
            productRepo.save(p3);

            // Product 4
            Product p4 = new Product();
            p4.setName("Gaming Lite");
            p4.setPrice(699.99);
            p4.setInv(2);
            Set<Part> p4parts = new HashSet<>();
            p4parts.add(cpu);
            p4parts.add(ram);
            p4parts.add(ssd);
            p4parts.add(psu);
            p4.setParts(p4parts);
            productRepo.save(p4);

            // Product 5
            Product p5 = new Product();
            p5.setName("Creator PC");
            p5.setPrice(899.99);
            p5.setInv(1);
            Set<Part> p5parts = new HashSet<>();
            p5parts.add(cpu);
            p5parts.add(ram);
            p5parts.add(ssd);
            p5parts.add(psu);
            p5parts.add(fan);
            p5.setParts(p5parts);
            productRepo.save(p5);

            System.out.println("Sample inventory loaded.");
        }

        System.out.println("Number of Products " + productRepo.count());
        System.out.println("Number of Parts " + partRepo.count());
    }
}
