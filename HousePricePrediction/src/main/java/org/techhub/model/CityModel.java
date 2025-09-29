package org.techhub.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Setter
@Getter
public class CityModel extends DistrictModel {
	private int CityId;
	private String CityName;

	@Override
	public String toString() {
		return " [cityId=" + CityId + ", cityName=" + CityName + "]";
	}

}
