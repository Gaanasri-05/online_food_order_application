package orderapp.controller;

import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import orderapp.dto.ResponseStructure;
import orderapp.entity.Food;
import orderapp.entity.Order;
import orderapp.entity.Restaurant;
import orderapp.service.RestaurantService;

@RestController
@RequestMapping("/restaurant/api")

public class RestaurantController {
	
	@Autowired
	private RestaurantService restaurantService;
	@PostMapping("/save")
	
	public ResponseEntity<ResponseStructure<Restaurant>>createRestaurant(@RequestBody Restaurant restaurant){
		Restaurant response=restaurantService.createRestaurant(restaurant);
		ResponseStructure apiResponse= new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Restaurant object created Successfully!");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
		
	}
	@GetMapping("/get/{id}")
	public ResponseEntity<ResponseStructure<Restaurant>>getById(@PathVariable Integer id){
		Restaurant response=restaurantService.getById(id);
		ResponseStructure apiResponse= new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Restaurant object Found!");
		apiResponse.setStatusCode(HttpStatus.FOUND.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.FOUND);
	}

	
	@GetMapping("/get")
	public ResponseEntity<ResponseStructure<Page>>getAllRestaurant(@RequestParam(defaultValue="0",required=false)int pageNum,@RequestParam(defaultValue="3",required=false)int pageSize,@RequestParam(defaultValue="createdAt",required=false)String sortBy){
		Page response=restaurantService.getAllRestaurants(pageNum,pageSize,sortBy);
		ResponseStructure apiResponse= new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Restaurant object Found!");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return ResponseEntity.ok(apiResponse); 
		
		
	}
	
	@PutMapping("/update/{id}")
	
 public ResponseEntity<ResponseStructure <Restaurant>>updaterestaurant(@PathVariable Integer id,@RequestBody Restaurant Updatedrestaurant ){
		Restaurant response=restaurantService.updateRestaurant(id, Updatedrestaurant);
		ResponseStructure apiResponse= new ResponseStructure<>();
		apiResponse.setData(response);
		apiResponse.setMessage("Restaurant Updated!");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		
		return ResponseEntity.ok(apiResponse);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity DeleteRestaurant(@PathVariable Integer id){
	    restaurantService.deleteRestaurant(id);
	    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		
	}
	
	@PostMapping("/{restaurantId}/assignFood")
	public ResponseEntity<ResponseStructure<Restaurant>> assignFood(@PathVariable Integer restaurantId, @RequestBody Set<Integer> food){
		Restaurant restaurant = restaurantService.assignFood(restaurantId, food);
		ResponseStructure<Restaurant> apiResponse = new ResponseStructure<>();
		apiResponse.setData(restaurant);
		apiResponse.setMessage("Assigned");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	@GetMapping("/{id}/getAll")
	public ResponseEntity<ResponseStructure<List<Food>>> getFoodByRestaurant(@PathVariable Integer id){
		ResponseStructure<List<Food>> apiResponse = new ResponseStructure();
		apiResponse.setData(restaurantService.findFoodByRestaurantId(id));
		apiResponse.setMessage("Food items found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	@GetMapping("/{id}/getAllOrders")
	public ResponseEntity<ResponseStructure<List<Order>>> getOrdersByRestaurant(@PathVariable Integer id){
		ResponseStructure<List<Order>> apiResponse = new ResponseStructure();
		apiResponse.setData(restaurantService.findOrdersByRestaurantId(id));
		apiResponse.setMessage("Orders found");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		return ResponseEntity.ok(apiResponse);
	}
	
	
}
	

