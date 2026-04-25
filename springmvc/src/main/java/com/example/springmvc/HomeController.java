package com.example.springmvc;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.servlet.ModelAndView; 
import com.example.springmvc.model.Alien;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
// import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.springmvc.dao.AlienDao;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class HomeController {

    @Autowired
    private AlienDao dao;

    @ModelAttribute
    public void modelData(Model m){
        m.addAttribute("result", "Aliens");
    }

    @RequestMapping("/")
    public String home(){
        System.out.println("Home page requested");
        return "index";
    }

    // @RequestMapping("/add")

    // public ModelAndView add(@RequestParam("num1") int i, @RequestParam("num2") int j){
        
    //     ModelAndView mv = new ModelAndView();
    //     mv.setViewName("result");

    //     int sum = i + j;
        
    //     // session.setAttribute("sum", sum);

    //     mv.addObject("sum", sum);

    //     return mv;
    // }

    @GetMapping("/getAlien")
    public String getAlien(Model m){

        // List<Alien> aliens = Arrays.asList(new Alien(101, "Alien1"), new Alien(102, "Alien2"), new Alien(103, "Alien3"));
        m.addAttribute("aliens", dao.getAlien());
        return "showAliens";
    }

    @PostMapping("/addAlien")
    public String addAlien(@ModelAttribute("result") Alien a){
        dao.addAlien(a);
        return "showAliens";
    }
}
