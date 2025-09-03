package api.endpoints;

/*
 Swagger URI --> https://petstore.swagger.io
 
 Create User(POST) :https://petstore.swagger.io/v2/user
 Get USer(Get) :  https://petstore.swagger.io/v2/user/{username}
 Update User(Update) : https://petstore.swagger.io/v2/user/{username}
 Delete User(Delete) : https://petstore.swagger.io/v2/user/{username}
 
 */

public class Routes {
	
	public static String base_url="https://petstore.swagger.io/v2";
	
	//User Model
	
	public static String post_url=base_url+"/user";
	public static String get_url=base_url+"/user/{username}";
	public static String update_url=base_url+"/user/{username}";
	public static String delete_url=base_url+"/user/{username}";
	
	//Store Module
	  //Here you will Create Store Module URL's
	
	//Pet Model
	  //Here you will create Pet Model URL's
	
}
