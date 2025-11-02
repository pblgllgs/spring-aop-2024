package com.pblgllgs.sb3aop.user;
/*
 *
 * @author pblgl
 * Created on 01-05-2024
 *
 */

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/messages")
@Slf4j
public class MessageController {

    @GetMapping
    public String getMessage() {
        log.info("getMessage");
        return "This is a message";
    }
}
