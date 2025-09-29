package org.techhub.model;

import java.util.*;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Setter
@Getter
public class PropertyModel {
	private WardModel model = new WardModel();
	private int propertyId;
	private String propertyName;
	private String address;
	private int price;
	private int area;
	private List<AmenityModel> list;
}
