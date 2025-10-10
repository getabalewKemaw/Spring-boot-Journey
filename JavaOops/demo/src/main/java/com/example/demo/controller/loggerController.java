package com.example.demo.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class loggerController {

    //create a loger instance
    private  static final Logger logger=LoggerFactory.getLogger(loggerController.class);
    @GetMapping("/testlog")
    public String test(){
    
        logger.info("this is an info message using logger");
        logger.warn("this is a warning message using logger");
        logger.error("this is an error message using logger");
        logger.trace("this is a trace message using logger");
        logger.debug("this is a debug message using logger");
      
  return"pleas chek u  consoel to see the logs ";
    }
    


}
