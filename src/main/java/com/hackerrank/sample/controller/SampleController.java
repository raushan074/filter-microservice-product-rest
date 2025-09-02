package com.hackerrank.sample.controller;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.hackerrank.sample.dto.FilteredProducts;
import com.hackerrank.sample.dto.ProdInfo;
import com.hackerrank.sample.dto.SortedProducts;

@RestController
public class SampleController {

	
	   final String uri = "https://jsonmock.hackerrank.com/api/inventory";
	   RestTemplate restTemplate = new RestTemplate();
	   String result = restTemplate.getForObject(uri, String.class);			
	   JSONObject root = new JSONObject(result);
	   
	   JSONArray data = root.getJSONArray("data");


	   
	   
		
		@CrossOrigin
		@GetMapping("/filter/price/{initial_price}/{final_price}")  
		private ResponseEntity< ArrayList<FilteredProducts> > filtered_books(@PathVariable("initial_price") int init_price , @PathVariable("final_price") int final_price)   
		{  
			
			try {


					ArrayList<FilteredProducts> books = new ArrayList<FilteredProducts>();

					for(int i=0;i<data.length();i++){
						   
						   JSONObject item=data.getJSONObject(i);
						   int price=item.getInt("price");

						   if(price >=init_price && price <=final_price){

							String barcode=item.getString("barcode");
                                
							  FilteredProducts filteredProducts=new FilteredProducts(barcode);

							  books.add(filteredProducts);
                                
						   }
					}

					if(books.isEmpty()){
						  return ResponseEntity.notFound().build();
					}


			
				    return new ResponseEntity<ArrayList<FilteredProducts>>(books,HttpStatus.OK);

			   
			    
			}catch(Exception E)
				{
	   	System.out.println("Error encountered : "+E.getMessage());
	    return new ResponseEntity<ArrayList<FilteredProducts>>(HttpStatus.NOT_FOUND);
				}
			
		}  
		
		
		@CrossOrigin
		@GetMapping("/sort/price")  
		private ResponseEntity<SortedProducts[]> sorted_books()   
		{  
			
			try {
				

				 

				   ArrayList<ProdInfo>prodInfos=new ArrayList<>();


			     for(int i=0;i<data.length ();i++){
					   
					       JSONObject item=data.getJSONObject(i);

						   Integer price=item.getInt("price");
						   String barcode=item.getString("barcode");

						
						   prodInfos.add(new ProdInfo(price, barcode));

				 }

				 prodInfos.sort((p1,p2)->p1.getPrice().compareTo(p2.getPrice()));

                   SortedProducts[] ans=new SortedProducts[prodInfos.size()];
                   
				   int index=0;

				   for( ProdInfo p:prodInfos){

					   String barcode=p.getBarCode();
                       ans[index++]=new SortedProducts(barcode);
				   }
		         
	
			    return new ResponseEntity<SortedProducts[]>(ans, HttpStatus.OK);
			    
			}catch(Exception E)
				{
	   	System.out.println("Error encountered : "+E.getMessage());
	    return new ResponseEntity<SortedProducts[]>(HttpStatus.NOT_FOUND);
				}
			
		}  
		
		
	
}
