package org.techhub.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Setter
@Getter
public class StateModel {
	private int StateId;
	private String StateName;

	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}

		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}

		StateModel model = (StateModel) obj;

		return this.StateId == model.StateId && obj.equals(this.StateName) && obj.equals(model.getClass());
	}

	public int hashCode() {
		return StateId * 10000;
	}

}
