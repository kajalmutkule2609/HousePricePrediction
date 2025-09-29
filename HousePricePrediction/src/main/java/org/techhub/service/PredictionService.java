package org.techhub.service;

import java.util.List;

public interface PredictionService {
	public int getMeanOfX(int wardId);

	public int getMeanOfY(int wardId);

	public List<Integer> getDeviationOfX(int wardId);

	public List<Integer> getDeviationOfY(int wardId);

	public List<Integer> calDevOfX(int wardId);

	public List<Integer> calDevOfY(int wardId);

	public List<Integer> getDevOfXY(int wardId);

	public Integer getProdOfDevOfXY(int wardId);

	public Integer getSquareOfDevOfX(int wardId);
}
