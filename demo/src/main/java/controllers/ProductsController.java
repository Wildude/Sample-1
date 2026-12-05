package controllers;

//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;


//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.web.bind.annotation.RequestParam;

//import services.ProductService;
//import model.Product;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.GetMapping;


/*
@Controller // stereotype annotation
public class ProductsController {
    private final ProductService productService;
    public ProductsController(
        ProductService productService) {
            this.productService = productService;
    }
    // @RequestMapping("/products") since method = RequestMethod.GET by default 
    // but this dedicated annotation is better
    @GetMapping("/products")
    public String viewProducts(Model model){
        var products = productService.findAll();
        model.addAttribute("products", products);
        return "products.html";
    }
    // @RequestMapping(path = "/products", method = RequestMethod.POST) is the lengthy equivalent
    @PostMapping("/products")
    public String addProduct(
            @RequestParam String name,
            @RequestParam double price,
            //Product p,
            Model model
        ){
        Product p = new Product();
        p.setName(name);
        p.setPrice(price);
        productService.addProduct(p);

        var products = productService.findAll();
        model.addAttribute("products", products);
        return "products.html";
    }
}
 */