package org.techhub.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class WardModel extends CityModel {
	private int WardId;
	private String WardName;
	private String PinCode;

}
