package com.example.ABC.TYRES.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ABC.TYRES.model.Tyres;
import com.example.ABC.TYRES.service.TyresService;


@RestController
@RequestMapping("/Tyres")
public class TyresController {
    
	@Autowired
	TyresService tyservice;
	
	@GetMapping
	public String home() {
		return "Welcome To Our ABC Tyres Company";
	}
	
	@PostMapping("/addtyres")
	ResponseEntity<Tyres> addtyres(@RequestBody Tyres ty){
		return new ResponseEntity<>(tyservice.tyrescreate(ty),HttpStatus.CREATED);
	}
//	String addtyres(@RequestBody Tyres ty) {
//		tyservice.tyrescreate(ty);
//		return "Tyres Added SuccesFully";
//	}
	
	@GetMapping("/gettyres")
	ResponseEntity<List<Tyres>> gettyres(){
		 return new ResponseEntity<>(tyservice.getalltyres(),HttpStatus.OK);
	}
	
	@GetMapping("/gettyres/{id}")
	ResponseEntity<Tyres>getonetyre(@PathVariable int id){
		return new ResponseEntity<>(tyservice.getbyid(id),HttpStatus.OK);
	}
	@PutMapping("/edittyre/{id}")
	
	ResponseEntity<Tyres> tyreedit(@PathVariable int id,@RequestBody Tyres tyre ){
	   try {
		    Tyres ty=tyservice.tyresupdate(id, tyre);
		    return new ResponseEntity<>(ty,HttpStatus.OK);
	    }catch(RuntimeException ex) {
		    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	   }
		
	}
	
	@DeleteMapping("deletetyre/{id}")
    String deletetyre(@PathVariable int id) {
		  tyservice.deletebyid(id);
		  return "This Tyre Id["+id+"] Is Deleted...";
	}
	
	@GetMapping("/page")
	 ResponseEntity<Page<Tyres>> pagefind(@RequestBody int page,@RequestBody int size){
	
		return new ResponseEntity<Page<Tyres>>(tyservice.pagetype(page, size),HttpStatus.OK);
	}
	
}
