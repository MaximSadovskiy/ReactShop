package org.proj.reactshop.controller;

import org.proj.reactshop.model.Users;
import org.proj.reactshop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

//import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    @Autowired
    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String list(Model model) {
        List<Users> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "user";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("user", new Users());
        return "users/form";
    }

    @PostMapping
    public String create(@ModelAttribute("user") Users user,
                         BindingResult br,
                         RedirectAttributes ra) {
        if (br.hasErrors()) {
            return "users/form";
        }
        userRepository.save(user);
        ra.addFlashAttribute("success", "User created");
        return "redirect:/users";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Users user = userRepository.findById(id).orElse(null);
        if (user == null) {
            ra.addFlashAttribute("error", "User not found");
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        return "users/view";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes ra) {
        Users user = userRepository.findById(id).orElse(null);
        if (user == null) {
            ra.addFlashAttribute("error", "User not found");
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        return "users/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute("user") Users user,
                         BindingResult br,
                         RedirectAttributes ra) {
        if (br.hasErrors()) {
            return "users/form";
        }
        user.setId(id);
        userRepository.save(user);
        ra.addFlashAttribute("success", "User updated");
        return "redirect:/users/" + id;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        userRepository.deleteById(id);
        ra.addFlashAttribute("success", "User deleted");
        return "redirect:/users";
    }
}
