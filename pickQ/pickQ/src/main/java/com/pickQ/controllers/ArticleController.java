package com.pickQ.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ArticleController {
   @GetMapping("/article/createContents")
    public String newArticleForm(){
        return "articles/createContents";
    }
}