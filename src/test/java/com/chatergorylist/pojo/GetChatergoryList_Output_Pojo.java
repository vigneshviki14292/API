package com.chatergorylist.pojo;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetChatergoryList_Output_Pojo {
	
	public int status;
    public String message;
    public ArrayList<Datum> data;


}
