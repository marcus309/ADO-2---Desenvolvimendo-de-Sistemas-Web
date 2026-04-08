package br.com.carstore.carstore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CarController {

    @Autowired
    private CarService carService;

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("cars", carService.findAll());
        return "dashboard";
    }

    @PostMapping("/dashboard/save")
    public String saveCar(Car car) {
        if (car.getId() != null) {
            // Se já tem ID, chama o método de atualizar (Passo 11 da ADO)
            carService.update(car.getId(), car);
        } else {
            // Se não tem ID, salva um novo
            carService.save(car);
        }
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard/delete/{id}")
    public String deleteCar(@PathVariable Long id) {
        // Chama o método de deletar (Passo 11 da ADO)
        carService.deleteById(id);
        return "redirect:/dashboard";
    }
}