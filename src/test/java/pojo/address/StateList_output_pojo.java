package pojo.address;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StateList_output_pojo {
	
	public int status;
    public String message;
    public ArrayList<Datum> data;


}
