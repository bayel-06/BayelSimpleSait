package com.example.BayelSimpleSait.controller;

import com.example.BayelSimpleSait.dto.UserDto;
import com.example.BayelSimpleSait.service.UserService;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class UserController {

    private final UserService userService;


    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("user", new UserDto());
        return "index";
    }

    @PostMapping("/save")
    public String saveUser(
            @Valid @ModelAttribute("user") UserDto userDto,
            BindingResult bindingResult
    ){
        if (bindingResult.hasErrors()){
            return "index" ;
        }
        userService.saveUser(userDto);
        return "redirect:/";

    }

    @GetMapping("/search")
    public String searchUsers(@RequestParam(required = false) String username, Model model) {
        model.addAttribute("searchUsername", username);

        if (username != null) {
            model.addAttribute("results", userService.searchByUsername(username));
        }

        return "search";
    }
    @PostMapping("/delete")
    public String deleteUser(@RequestParam String username,
                             RedirectAttributes redirectAttributes) {
        long deletedCount = userService.deleteUser(username);

        if (deletedCount > 0) {
            redirectAttributes.addFlashAttribute("deletedMessage", "Пользователь удалён из базы");
        } else {
            redirectAttributes.addFlashAttribute("deletedMessage", "Пользователь с таким именем не найден");
        }

        return "redirect:/search";
    }
    @PostMapping("/update-surname")
    public String updateSurname(@RequestParam String username,
                                @RequestParam String surname,
                                RedirectAttributes redirectAttributes) {
        boolean updated = userService.renameUser(username, surname);

        if (updated) {
            redirectAttributes.addFlashAttribute("message", "Фамилия обновлена");
        } else {
            redirectAttributes.addFlashAttribute("message", "Не удалось обновить фамилию (пользователь не найден или пустое поле)");
        }

        return "redirect:/search";
    }

}
