package org.techhub.repository;

import java.util.List;

public interface PredictionRepository {
	public int getMeanOfX(int wardId);

	public int getMeanOfY(int wardId);

	public List<Integer> getDeviationOfX(int wardId);

	public List<Integer> getDeviationOfY(int wardId);
}
