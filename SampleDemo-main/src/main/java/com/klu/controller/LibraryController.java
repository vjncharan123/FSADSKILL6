package com.klu.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

 @GetMapping("/welcome")
 public String welcome() {
  return "Welcome to Library System";
 }

 @GetMapping("/count")
 public int count() {
  return 100;
 }

 @GetMapping("/price")
 public double price() {
  return 299.99;
 }

 @GetMapping("/books")
 public List<String> books() {
  return Arrays.asList("Java","Spring Boot","Hibernate");
 }

 @GetMapping("/books/{id}")
 public String getBook(@PathVariable int id) {
  return "Book ID: " + id;
 }

 @GetMapping("/search")
 public String search(@RequestParam String title) {
  return "Searching for book: " + title;
 }

 @GetMapping("/author/{name}")
 public String author(@PathVariable String name) {
  return "Books written by: " + name;
 }

}