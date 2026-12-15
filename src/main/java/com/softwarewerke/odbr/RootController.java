package com.softwarewerke.odbr;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import springfox.documentation.annotations.ApiIgnore;

@Controller
public class RootController {

    @ApiIgnore
    @RequestMapping(value = "/", method = RequestMethod.GET)
    public String root() {
        return "redirect:/swagger-ui.html";
    }
}
