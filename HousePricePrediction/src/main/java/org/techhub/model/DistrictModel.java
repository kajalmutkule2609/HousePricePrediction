package org.techhub.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Setter
@Getter

public class DistrictModel extends StateModel {
	private int DistId;
	private String DistName;

}
