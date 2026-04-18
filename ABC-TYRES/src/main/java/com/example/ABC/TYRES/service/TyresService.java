package com.example.ABC.TYRES.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.example.ABC.TYRES.model.Tyres;
import com.example.ABC.TYRES.repository.TyresRepository;

@Service
public class TyresService {
     
	 @Autowired
	 private TyresRepository tyresrepo;
	     ///tyres detail added
	 public Tyres tyrescreate(Tyres tyres) {
		 return tyresrepo.save(tyres);
		    
     }
	 
	 	 ///getall tyres detail 
	 public List<Tyres> getalltyres(){
		  return tyresrepo.findAll();
	 }
	 
	     ///get Single tyres detail
	 public Tyres getbyid(int id) {
		 Optional<Tyres> ty=tyresrepo.findById(id);
		 if(!ty.isPresent()) {
			 throw new RuntimeException("This Tyres Id["+id+"] Is Not Found...");
		 }
		 Tyres tyres=ty.get();
		 return tyres;
	 }
	      ///edit tyres detail
	 public Tyres tyresupdate(int id,Tyres tyre) {
		 Tyres ty=tyresrepo.findById(id).
				 orElseThrow(()->new RuntimeException("This Id["+id+"] Is Not Found"));
		 
				ty.setSize(tyre.getSize());
				ty.setType(tyre.getType());
				ty.setPrice(tyre.getPrice());
				ty.setMdate(tyre.getMdate());
				ty.setWyears(tyre.getWyears());
				return tyresrepo.save(ty);
				
	 }

	       ///delete tyres delete
	 public void deletebyid(int id) {
		 Optional<Tyres> ty=tyresrepo.findById(id);
		 if(!ty.isPresent()) {
			 throw new RuntimeException("This Tyres Id["+id+"] Is Not Found...");
		 }
		 Tyres tyres=ty.get();
		 tyresrepo.delete(tyres);
	 }
	 
	 public Page<Tyres> pagetype(int page,int size){
		 Pageable pageable=PageRequest.of(page, size);
		 return tyresrepo.findAll(pageable);
	 }
}
