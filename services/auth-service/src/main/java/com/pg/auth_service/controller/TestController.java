package com.pg.auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/user/test")
    public String userTest() {
        return "USER API accessed successfully";
    }

	/*
	 * @GetMapping("/admin/test") public String adminTest() { return
	 * "ADMIN API accessed successfully"; }
	 */
}