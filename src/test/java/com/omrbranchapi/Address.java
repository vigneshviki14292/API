package com.omrbranchapi;

import java.util.ArrayList;
import java.util.List;

import com.apibaseclass.APIBaseClass;
import com.deleteaddress.pojo.DeleteUserAddress_Input_Pojo;
import com.deleteaddress.pojo.DeleteUserAddress_Output_Pojo;
import com.updateAddress.pojo.UpdateUserAddress_Input_Pojo;
import com.updateAddress.pojo.UpdateUserAddress_Output_pojo;

import city.pojo.City;
import city.pojo.CityList_Input_Pojo;
import city.pojo.CityList_Output_pojo;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import pojo.address.AddUserAdderss_Input_Pojo;
import pojo.address.AddUserAddress_Output_Pojo;
import pojo.address.Datum;
import pojo.address.StateList_output_pojo;
import pojo.login.PostmanBasicAuthLogin_Output_Pojo;

public class Address extends APIBaseClass {
	String logtoken;
	String stateText;
	int stateIdNum;
	int cityid;
	String address_idText;
	
	public void addUserAddress() {

		initRestAssured();
		
		List<Header> listHeader=new ArrayList<>();
		Header h1=new Header ("accept","application/json");
		Header h2=new Header ("Authorization","Bearer "+logtoken);
		Header h3=new Header ("Content-Type","application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);
		Headers headers=new Headers(listHeader);
		addHeaders(headers);
		
		AddUserAdderss_Input_Pojo addUserAdderss_Input_Pojo=new AddUserAdderss_Input_Pojo("Vicky", "S", "9790049274", "AK",
				stateIdNum, cityid, 101, "605004", "home", "mudaliyarpet");
		
		addPayloadObject(addUserAdderss_Input_Pojo);
		
		Response response = getResponse("POST", "https://omrbranch.com/api/addUserAddress");
		AddUserAddress_Output_Pojo addUserAddress_Output_Pojo = response.as(AddUserAddress_Output_Pojo.class);
		String message = addUserAddress_Output_Pojo.getMessage();
		System.out.println(message);
		
		int address_id = addUserAddress_Output_Pojo.getAddress_id();
		address_idText = String.valueOf(address_id);
		System.out.println(address_idText);
	}
	
	public void getStateId() {
		
		initRestAssured();
		addHeader("accept", "application/json");
		Response response = getResponse("GET", "https://omrbranch.com/api/stateList");
		StateList_output_pojo stateList_output_pojo = response.as(StateList_output_pojo.class);
		
		String message = stateList_output_pojo.getMessage();
		System.out.println(message);
		
		int status = stateList_output_pojo.getStatus();
		System.out.println(status);
		
		ArrayList<Datum> data = stateList_output_pojo.getData();
		for (Datum datum : data) {
			String stateName = datum.getName();
			if (stateName.equals("Tamil Nadu")) {
				stateIdNum = datum.getId();
				System.out.println(stateIdNum);
				stateText = String.valueOf(stateIdNum);
				break;
			}
		}
	}
	
	public void getCityIdList(){

		initRestAssured();
		
		List<Header> listHeader=new ArrayList<>();
		Header h1=new Header ("accept","application/json");
		Header h2=new Header ("Content-Type","application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		Headers headers=new Headers(listHeader);
		addHeaders(headers);
		
		CityList_Input_Pojo cityList_Input_Pojo=new CityList_Input_Pojo(stateText);
		addPayloadObject(cityList_Input_Pojo);
		
		Response response = getResponse("POST", "https://omrbranch.com/api/cityList");
		CityList_Output_pojo cityList_Output_pojo = response.as(CityList_Output_pojo.class);
		ArrayList<City> data = cityList_Output_pojo.getData();
		for (City city : data) {
			String cityname = city.getName();
			if (cityname.equals("Yercaud")) {
				cityid = city.getId();
				System.out.println(cityid);
				break;
			}
		}
	}
	
	public void login() {
		
		initRestAssured();
		addHeader("accept", "application/json");
		addBasicAuth("vigneshviki14292@gmail.com", "Vicky$14$");
		Response response = getResponse("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);
		
		logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
		System.out.println(logtoken);
	}
	
	public void updateUserAddress() {
		
		initRestAssured();
		
		List<Header> listHeader=new ArrayList<>();
		Header h1=new Header ("accept","application/json");
		Header h2=new Header ("Authorization","Bearer "+logtoken);
		Header h3=new Header ("Content-Type","application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);
		Headers headers=new Headers(listHeader);
		addHeaders(headers);
		
		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo=new UpdateUserAddress_Input_Pojo(address_idText, "vicky", "S",
				"9790049274", "AKD", stateIdNum, cityid, 101, "605004", "mudaliyarpet", "Home");
		
		addPayloadObject(updateUserAddress_Input_Pojo);
		
		Response response = getResponse("PUT", "https://omrbranch.com/api/updateUserAddress");
		UpdateUserAddress_Output_pojo updateUserAddress_Output_pojo = response.as(UpdateUserAddress_Output_pojo.class);
		String message = updateUserAddress_Output_pojo.getMessage();
		System.out.println(message);
	}
	
	public void deleteUserAddress() {
		initRestAssured();
		
		List<Header> listHeader=new ArrayList<>();
		Header h1=new Header ("accept","application/json");
		Header h2=new Header ("Authorization","Bearer "+logtoken);
		Header h3=new Header ("Content-Type","application/json");
		listHeader.add(h1);
		listHeader.add(h2);
		listHeader.add(h3);
		Headers headers=new Headers(listHeader);
		addHeaders(headers);
		
		DeleteUserAddress_Input_Pojo deleteUserAddress_Input_Pojo=new DeleteUserAddress_Input_Pojo(address_idText);
		
		addPayloadObject(deleteUserAddress_Input_Pojo);
		
		Response response = getResponse("DELETE", "https://omrbranch.com/api/deleteAddress");
		DeleteUserAddress_Output_Pojo deleteUserAddress_Output_Pojo = response.as(DeleteUserAddress_Output_Pojo.class);
		String message = deleteUserAddress_Output_Pojo.getMessage();
		System.out.println(message);
	}
	public static void main(String[] args) {
		Address address=new Address();
		address.login();
		address.getStateId();
		address.getCityIdList();
		address.addUserAddress();
		address.updateUserAddress();
		address.deleteUserAddress();
	}
}
