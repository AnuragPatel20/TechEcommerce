package com.major.ecommerce.Controller;

import java.security.Principal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import com.major.ecommerce.Service.CategoryService;
import com.major.ecommerce.Service.ProductService;
import com.major.ecommerce.Model.BillingDetail;
import com.major.ecommerce.Model.Product;
import com.major.ecommerce.Model.User;
import com.major.ecommerce.Repo.UserRepository;
import com.major.ecommerce.global.GlobalData;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/user")
public class UserController {

    
	@Autowired
	CategoryService categoryService;
	
	@Autowired
	ProductService productService;

	@Autowired
	UserRepository userRepository;

	@PostMapping("/do-login")
	public String getPage() {
		return "shop";
	}
	@GetMapping("/shop") 
public String shop(Model model,
                   Principal principal,
                   @AuthenticationPrincipal org.springframework.security.oauth2.core.user.OAuth2User oauthUser) {

    // ✅ GOOGLE LOGIN
    if (oauthUser != null) {

        String email = oauthUser.getAttribute("email");
        String name = oauthUser.getAttribute("name");

        model.addAttribute("name", name);
        model.addAttribute("email", email);

        // 🔥 CHECK USER EXIST OR NOT
        Optional<User> user = userRepository.findByEmail(email);

        if (user.isEmpty()) {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setName(name);
            newUser.setPassword(""); // no password for google

            userRepository.save(newUser); // ✅ SAVE IN DB
        }
    }

    // ✅ FORM LOGIN
    if (principal != null && oauthUser == null) {
        model.addAttribute("email", principal.getName());
    }

    model.addAttribute("categories", categoryService.getAllCategory());
    model.addAttribute("products", productService.getAllProduct());
    model.addAttribute("cartCount", GlobalData.cart.size());

    return "shop";
}

	@GetMapping("/shop/category/{id}") 
	public String shopByCategory(Model model, @PathVariable int id) {
		model.addAttribute("categories", categoryService.getAllCategory());
		model.addAttribute("products", productService.getAllProductsByCategoryId(id));
		model.addAttribute("cartCount",GlobalData.cart.size());
		return "shop";
	}
	
	@GetMapping("/shop/viewproduct/{id}") 
	public String viewProduct(Model model, @PathVariable int id) {
		model.addAttribute("product", productService.getProductById(id).get());
		model.addAttribute("cartCount",GlobalData.cart.size());
		return "viewProduct";
	}

    @GetMapping("/addToCart/{id}")
	public String addToCart(@PathVariable int id) {
		GlobalData.cart.add(productService.getProductById(id).get());
		return "redirect:/user/shop";
		
	}
	
	@GetMapping("/cart")
	public String cartGet(Model model) {
		model.addAttribute("cartCount", GlobalData.cart.size());
		model.addAttribute("total", GlobalData.cart.stream().mapToDouble(Product::getPrice).sum());
		model.addAttribute("cart", GlobalData.cart);
		return "cart";
	}
	
	@GetMapping("/cart/removeItem/{index}") 
	public String cartItemRemove(@PathVariable int index) {
			GlobalData.cart.remove(index);
			return "redirect:/user/cart";
		}
	
	@GetMapping("/checkout")
	public String checkout(Model model) {
		model.addAttribute("billingDetail", new BillingDetail());
		model.addAttribute("total",GlobalData.cart.stream().mapToDouble(Product::getPrice).sum());
	    return "checkout";
	}

	@PostMapping("/payment")
	public String getMethodName(@ModelAttribute("billingDetail") BillingDetail billingDetail,Model model) {

		model.addAttribute("total",GlobalData.cart.stream().mapToDouble(Product::getPrice).sum());
		return "payment";
	}
	
	


}

