package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests {

	Faker faker;
	User userPayload;
	
	@BeforeClass
	public void setupData()
	
	{
		
		faker = new Faker();
		
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		
		
	}
	
	@Test (priority=1)
	public void TestPostUser()
	
	{
		Response response =  UserEndPoints.createUser(userPayload);
		response.then().log().all();
		
		
		Assert.assertEquals(response.getStatusCode(),200);
			
		
	}
	
	@Test (priority=2)
	public void testGetUserName()
	
	{
		Response response =  UserEndPoints.readUser(this.userPayload.getUsername());
		
		response.then().log().all();
		
		Assert.assertEquals(response.statusCode(), 200);
		
		
	}
	
	public void testUpdateUserByName()
	
	{  //Update Data using payload
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		
		Response response =  UserEndPoints.updateUser(this.userPayload.getUsername(),userPayload);
		response.then().log().body();
		
		
		Assert.assertEquals(response.getStatusCode(),200);
		
		//Checking data after Update
		
		Response responseAfterUpdate =  UserEndPoints.updateUser(this.userPayload.getUsername(),userPayload);
		response.then().log().body();
		
		Assert.assertEquals(response.getStatusCode(),200);
		
	}
	
	
	public void testDeleteUserName() {
		
		Response response =  UserEndPoints.deleteUser(this.userPayload.getUsername());
		Assert.assertEquals(response.getStatusCode(),200);
	}
	
	
	
}
