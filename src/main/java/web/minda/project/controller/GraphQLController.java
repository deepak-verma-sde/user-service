package web.minda.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import web.minda.project.entity.LoginMaster;
import web.minda.project.repositories.LoginMasterRepository;

@Controller
public class GraphQLController {
	
	@Autowired
	private LoginMasterRepository loginMasterRepository;
	
	@QueryMapping
	public List<LoginMaster> allPerson() {
	    return (List<LoginMaster>) loginMasterRepository.findAll();
	}
	
	@QueryMapping("person")
	public ResponseEntity<Object> getBook(@Argument String email){
		LoginMaster masterObject =  this.loginMasterRepository.findByEmail(email);
		return ResponseEntity.ok(masterObject);
		
	}

}
