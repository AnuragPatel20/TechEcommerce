package com.major.ecommerce.Controller;

import java.nio.file.OpenOption;
import java.security.Principal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.major.ecommerce.Config.Message;
import com.major.ecommerce.Config.messageType;
import com.major.ecommerce.Model.User;
import com.major.ecommerce.Repo.UserRepository;
import com.major.ecommerce.Service.ProductService;
import com.major.ecommerce.Service.UserService;
import com.major.ecommerce.global.GlobalData;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {


	@Autowired
	private UserService userService;


	@GetMapping({"/","/home"})
	public String home(Model model) {


		model.addAttribute("cartCount",GlobalData.cart.size());
		return "index";
	}
	

	@GetMapping("/login")
	public String getLoginPage() {
		return "login";
	}

	

    @GetMapping("/register") 
	public String registerGet(Model model,HttpSession session) {
		
	  String msg = (String) session.getAttribute("message");

      if (msg != null) {
        model.addAttribute("message", msg);
        session.removeAttribute("message"); // clear after displaying
      }
		
		model.addAttribute("user",new User());
		return "register";
	}
	
    @PostMapping("/do-register")
    public String formProcess(@ModelAttribute("user") User user,HttpSession session,BindingResult result){

		

        if(result.hasErrors()){
            return "redirect:/register";
        }

        userService.saveUser(user);
        
       // Message message=Message.builder().content("Registration successfully  !! ").type(messageType.success).build();

        session.setAttribute("message","User Register Successfully !!");

        return "redirect:/register";
    }
}
