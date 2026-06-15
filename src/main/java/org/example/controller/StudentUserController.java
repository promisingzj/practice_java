package org.example.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentUserController {

    @GetMapping ("/getUser")
    public String getUser(){
         int i = 0;
        while (i<0){
           i++ ;
        }
        return "hello student user你是谁gemini但是看见还是觉得你就他们诗歌失败东西我草泥马";
    }
}
