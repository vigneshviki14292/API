package city.pojo;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Data
@AllArgsConstructor
public class CityList_Output_pojo {
	public int status;
    public String message;
    public ArrayList<City> data;

}
