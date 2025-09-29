package org.techhub.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AmenityModel extends PropertyModel {
	private int amenityId;
	private String amenityName;
	private int price;
}
