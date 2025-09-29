package org.techhub.service;

import java.util.ArrayList;
import java.util.List;

import org.techhub.repository.*;

public class PredictionServiceImp implements PredictionService {
	PredictionRepository predRepository = new PredictionRepositoryImp();
	List<Integer> devOfX;
	List<Integer> devOfY;
	List<Integer> prodOfDevOfXY;
	List<Integer> squareOfDevOfX ;

	@Override
	public int getMeanOfX(int wardId) {

		return predRepository.getMeanOfX(wardId);
	}

	@Override
	public int getMeanOfY(int wardId) {

		return predRepository.getMeanOfY(wardId);
	}

	@Override
	public List<Integer> getDeviationOfX(int wardId) {
		return predRepository.getDeviationOfX(wardId);
	}

	@Override
	public List<Integer> getDeviationOfY(int wardId) {
		return predRepository.getDeviationOfY(wardId);
	}

	@Override
	public List<Integer> calDevOfX(int wardId) {
		List<Integer> devOfX=this.getDeviationOfX(wardId);
		int count = 0;
		for (Integer val : devOfX) {
			int result = val - this.getMeanOfX(wardId);
			devOfX.set(count, result);
			++count;
		}
		return devOfX;
	}

	@Override
	public List<Integer> calDevOfY(int wardId) {
		List<Integer> devOfY=this.getDeviationOfY(wardId);
		int count = 0;
		for (Integer val : devOfY) {
			int result = val - this.getMeanOfY(wardId);
			devOfY.set(count, result);
			++count;
		}
		return devOfY;
	}

	@Override
	public List<Integer> getDevOfXY(int wardId) {
		List<Integer> prodOfDevOfXY = new ArrayList<Integer>();
		for (int i = 0; i < this.calDevOfX(wardId).size(); i++) {
			Integer valX = devOfX.get(i);
			Integer valY = devOfY.get(i);
			Integer prod = valX * valY;
			prodOfDevOfXY.add(prod);
		}
		return prodOfDevOfXY;
	}

	@Override
	public Integer getProdOfDevOfXY(int wardId) {
		int sumOfProdOfDev = 0;
		for (Integer val : prodOfDevOfXY) {
			sumOfProdOfDev += val;
		}
		return sumOfProdOfDev;
	}

	@Override
	public Integer getSquareOfDevOfX(int wardId) {
		List<Integer> squareOfDevOfX = new ArrayList<Integer>();
		int squareSumOfDevOfX = 0;
		for (Integer val : devOfX) {
			squareOfDevOfX.add(val * val);
			squareSumOfDevOfX += (val * val);
		}
		return squareSumOfDevOfX;
	}
}
