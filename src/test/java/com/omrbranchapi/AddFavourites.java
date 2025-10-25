package com.omrbranchapi;

import java.util.ArrayList;
import java.util.List;

import com.apibaseclass.APIBaseClass;
import com.chatergorylist.pojo.ChildCatList;
import com.chatergorylist.pojo.Datum;
import com.chatergorylist.pojo.GetChatergoryList_Output_Pojo;
import com.getuserfavourites.pojo.GetUserFavourites_Output_Pojo;
import com.manageUserFavourite.pojo.ManageUserFavourite_Input_Pojo;
import com.manageUserFavourite.pojo.ManageUserFavourite_Output_Pojo;
import com.productList.Pojo.ProductList_Input_Pojo;
import com.productList.Pojo.ProductList_Output_Pojo;
import com.productList.Pojo.Variation;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import pojo.login.PostmanBasicAuthLogin_Output_Pojo;

public class AddFavourites extends APIBaseClass{

	String logtoken;
	String categoryText;
	String productIdText;
	String varientIdText;
	
public void login() {
		
		initRestAssured();
		addHeader("accept", "application/json");
		addBasicAuth("vigneshviki14292@gmail.com", "Vicky$14$");
		Response response = getResponse("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");
		PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response.as(PostmanBasicAuthLogin_Output_Pojo.class);
		String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
		System.out.println(first_name);
		
		logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
	
}

public void chatergoryList() {
	
	initRestAssured();
	addHeader("accept", "application/json");
	
	Response response = getResponse("GET", "https://omrbranch.com/api/categoryList");
	
	GetChatergoryList_Output_Pojo getChatergoryList_Output_Pojo = response.as(GetChatergoryList_Output_Pojo.class);
	String message = getChatergoryList_Output_Pojo.getMessage();
	System.out.println(message);
	
	ArrayList<Datum> data = getChatergoryList_Output_Pojo.getData();
	
	for (Datum datum : data) {
		String categoryName = datum.getName();
		if (categoryName.equals("Grocery")) {
			ArrayList<ChildCatList> child_cat_list = datum.getChild_cat_list();
			for (ChildCatList childCatList : child_cat_list) {
				String subCategoryname = childCatList.getName();
				if (subCategoryname.equals("Fruit & Nuts")) {
					int categoryid = childCatList.getId();
					System.out.println(categoryid);
					categoryText = String.valueOf(categoryid);
					break;
				}
			}
		}
	}
}

public void productList() {
	
	initRestAssured();
	
	List<Header> listHeader=new ArrayList<>();
	Header h1=new Header ("accept","application/json");
	Header h2=new Header ("Content-Type","application/json");
	listHeader.add(h1);
	listHeader.add(h2);
	Headers headers=new Headers(listHeader);
	addHeaders(headers);
	
	ProductList_Input_Pojo productList_Input_Pojo=new ProductList_Input_Pojo(categoryText, "0");
	addPayloadObject(productList_Input_Pojo);
	Response response = getResponse("POST", "https://omrbranch.com/api/productList");
	ProductList_Output_Pojo productList_Output_Pojo = response.as(ProductList_Output_Pojo.class);
	productList_Output_Pojo.getMessage();
	
	ArrayList<com.productList.Pojo.Datum> data = productList_Output_Pojo.getData();
	
	for (com.productList.Pojo.Datum datum : data) {
		 String productName = datum.getName();
		 if (productName.equals("Nuts & Seeds - Raw Peanut")) {
			ArrayList<Variation> variations = datum.getVariations();
			for (Variation variation : variations) {
				String specifications = variation.getSpecifications();
				if (specifications.equals("1 kg")) {
					int id = variation.getId();
					System.out.println(id);
					varientIdText = String.valueOf(id);
					
					int product_id = variation.getProduct_id();
					productIdText = String.valueOf(product_id);
					System.out.println(product_id);
					break;
				}
			}
		 }
		}
}

public void manageUserFavorites() {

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
	
	ManageUserFavourite_Input_Pojo manageUserFavourite_Input_Pojo=new ManageUserFavourite_Input_Pojo(productIdText, varientIdText);
	addPayloadObject(manageUserFavourite_Input_Pojo);
	
	Response response = getResponse("POST", "https://omrbranch.com/api/manageUserFavourite");
	ManageUserFavourite_Output_Pojo manageUserFavourite_Output_Pojo = response.as(ManageUserFavourite_Output_Pojo.class);
	
	String message = manageUserFavourite_Output_Pojo.getMessage();
	System.out.println(message);
}

public void getUserFavorites() {

	initRestAssured();
	
	List<Header> listHeader=new ArrayList<>();
	Header h1=new Header ("accept","application/json");
	Header h2=new Header ("Authorization","Bearer "+logtoken);
	listHeader.add(h1);
	listHeader.add(h2);
	Headers headers=new Headers(listHeader);
	addHeaders(headers);
	
	Response response = getResponse("GET", "https://omrbranch.com/api/getUserFavourites");
	GetUserFavourites_Output_Pojo getUserFavourites_Output_Pojo = response.as(GetUserFavourites_Output_Pojo.class);
	String message = getUserFavourites_Output_Pojo.getMessage();
	System.out.println(message);
}

public static void main(String[] args) {
	
	AddFavourites addFavourites=new AddFavourites();
	addFavourites.login();
	addFavourites.chatergoryList();
	addFavourites.productList();
	addFavourites.manageUserFavorites();
	addFavourites.getUserFavorites();
	
}

}