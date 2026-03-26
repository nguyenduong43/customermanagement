package org.example.customermanagement.controller;

import org.example.customermanagement.model.Customer;
import org.example.customermanagement.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;
    @GetMapping()
    public ModelAndView showList(){
        ModelAndView modelAndView = new ModelAndView("list");
        List<Customer> customers = customerService.findAll();
        modelAndView.addObject("customers", customers);
        return modelAndView;
    }
    @GetMapping("/{id}")
    public ModelAndView showInformation(@PathVariable("id") Long id){
        ModelAndView modelAndView = new ModelAndView("info");
        Customer customer=customerService.findById(id);
        if (customer==null){
            return new ModelAndView("redirect:/customers");
        }
        modelAndView.addObject("customers", customer);
        return modelAndView;
    }
    @PostMapping("/update")
    public String updateCustomer(@ModelAttribute Customer customer){
        customerService.save(customer);
        return "redirect:/customers";
    }

}
