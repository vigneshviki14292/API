package com.omrbranchapi;

import com.apibaseclass.APIBaseClass;

import io.restassured.response.Response;
import pojo.login.PostmanBasicAuthLogin_Output_Pojo;

public class Login extends APIBaseClass {
	
	public void login() {
		
		initRestAssured();
		addHeader("accept", "application/json");
		addBasicAuth("vigneshviki14292@gmail.com", "Vicky$14$");
		Response response = getResponse("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);
		
		String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		System.out.println(logtoken);
}
	public static void main(String[] args) {
		Login login=new Login();
		login.login();
	}

}
