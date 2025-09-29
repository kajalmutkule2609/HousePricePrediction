package org.techhub.clientapp;

import java.util.*;
import org.techhub.model.*;
import org.techhub.service.*;
import org.apache.log4j.*;

public class HousePricePrediction {
	static int cnt = 0;
	static int cnt1 = 0;
	static int distcnt = 0;
	static int citycnt = 0;
	static int wcnt = 0;
	private static final Logger logger = Logger.getLogger(HousePricePrediction.class);
	static {
		logger.info("Initializing Log4j");
		BasicConfigurator.configure();
		FileAppender fileAppender = new FileAppender();
		fileAppender.setFile("logs/house-price-prediction.log");
		fileAppender.setLayout(new PatternLayout("%d{yyyy-MM-dd HH:mm:ss} %-5p %c{1}:%L - %m%n"));

		logger.addAppender(fileAppender);
	}

	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);
		StateService stateService = new StateServiceImp();
		CityService cityService = new CityServiceImp();
		AmenityService amenityService = new AmenityServiceImp();
		PredictionService predService = new PredictionServiceImp();
		logger.debug("Main Method Started..\nStateService,CityService and AmenityService Created ...");
		do {
			showMenu();
			System.out.print("Enter Choice:");
			int choice = sc.nextInt();
			System.out.println();
			switch (choice) {
			case 0:
				logger.info("Terminating ....");
				sc.nextLine();
				System.out.print("Are you Sure you want to exit:");
				String exit = sc.nextLine();
				if (exit.equalsIgnoreCase("yes")) {
					System.out.println("PROGRAM TERMINATED...");
					System.exit(0);
				}
				break;
			case 1:
				logger.info("Adding State ......");
				System.out.println("________________________________________");
				System.out.print("Enter State Name:");
				sc.nextLine();
				System.out.println(
						stateService.isAddNewState(new StateModel(0, sc.nextLine())) ? "State Added Successfully."
								: "State not added");
				break;
			case 2:
				logger.info("Displaying states..");
				System.out.println("________________________________________");
				Optional<Set<StateModel>> o = stateService.getAllStates();
				if (o.isPresent()) {
					Set<StateModel> states = o.get();
					if (states.isEmpty()) {
						System.out.println("StateMaster is Empty");
					} else {
						System.out.println();
						System.out.println("StateId\tStateName");
						states.forEach((state) -> System.out.println(state.getStateId() + "\t" + state.getStateName()));
					}
				} else {
					System.out.println("No Data Present in StateMaster Table..");
				}
				break;
			case 3:
				logger.info("Searching State....");
				System.out.println("________________________________________");
				sc.nextLine();
				System.out.print("Enter State to Search:");
				String state = sc.nextLine();
				if ((stateService.getStateName(state)) != null) {
					System.out.println("State Found..");
					System.out.println(new StateModel(0, state).getStateName());
				} else {
					System.out.println("State not found");
				}
				break;
			case 4:
				logger.info("Deleting State .....");
				System.out.println("________________________________________");
				sc.nextLine();
				System.out.print("Enter State to Delete:");
				if (stateService.isDeleteState(sc.nextLine())) {
					System.out.println("State Deleted Successfully........");
				} else {
					System.out.println("State Not Deleted....");
				}
				break;
			case 5:
				logger.info("Updating State Name...");
				System.out.println("________________________________________");
				sc.nextLine();
				System.out.print("Enter current State:");
				String currState = sc.nextLine();
				System.out.print("Enter new State:");
				String newState = sc.nextLine();
				if (stateService.isUpdateState(currState, newState)) {
					System.out.println("State Update Successfully..");
				} else {
					System.out.println("State not updated !!!!!!!!!!");
				}
				break;
			case 6:
				logger.info("Adding Single District Under State...");
				System.out.println("________________________________________");
				sc.nextLine();
				System.out.print("Enter State Name:");
				state = sc.nextLine();
				if ((stateService.getStateName(state)) != null) {
					System.out.print("Enter District Name:");
					if (stateService.isAssociateDistToState(state, sc.nextLine())) {
						System.out.println("District added under state");
					} else {
						System.out.println("District not added under state");

					}
				} else {
					System.out.println("State Not Found !!!");
				}
				break;
			case 7:
				logger.info("Adding Bulk District Data Under State....");
				System.out.println("________________________________________");
				sc.nextLine();
				System.out.print("Enter State Name:");
				state = sc.nextLine();
				if ((stateService.getStateName(state)) != null) {
					System.out.print("\nEnter FileName:");
					if (stateService.isAddBulkDistrict(state, sc.nextLine())) {
						System.out.println("Bulk Data Added successfully..");
					} else {
						System.out.println("Bulk Data Not Added !!");
					}
				} else {
					System.out.println("State not found !!!!");
				}
				break;
			case 8:
				sc.nextLine();
				logger.info("Displaying All Districts Under State...");
				System.out.println("________________________________________\nDisplay All District According to State");
				System.out.print("Enter StateName:");
				state = sc.nextLine();
				if ((stateService.getStateName(state)) != null) {
					Set<DistrictModel> districts = stateService.getAllDistricts(state);
					if (!districts.isEmpty()) {
						System.out.println("________________________________________");
						System.out.println("DistId\tDistName");
						districts.forEach(
								(district) -> System.out.println(district.getDistId() + "\t" + district.getDistName()));
					} else {
						System.out.println("No districts are present in the given state.");
					}
				} else {
					System.out.println("State Not Found !!!!!!!!");
				}

				break;
			case 9:
				sc.nextLine();
				logger.info("Deleting District.....");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName from which you want to Delete the District:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("State Found ..\nStateId\\tStateName");
						System.out.println(st.getStateId() + "\t" + st.getStateName());
						System.out.println("________________________________________\n");
						System.out.print("Enter District You Want To Delete:");
						String dist = sc.nextLine();
						if ((stateService.getDistrictByName(dist)) != null) {
							System.out.println("District Found......");
							if (stateService.isDeleteDistrict(dist)) {
								System.out.println("District Deleted Successfully...............");
							} else {
								System.out.println("District not deleted !!!!!!!!!!!");
							}
						} else {
							System.out.println("District not Found !!!!!!!!!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty !!!! cannot delete District !!!");
				}
				break;
			case 10:
				sc.nextLine();
				logger.info("Updating District .....");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt) + "\t" + state1.getStateName()));
					System.out.println("________________________________________");
					System.out.print("Enter StateName from which you want to Update the District:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("State Found ...........\nStateId\\tStateName");
						System.out.println(st.getStateId() + "\t" + st.getStateName());
						System.out.println("________________________________________");
						System.out.print("\nEnter District You Want To Update:");
						String dist = sc.nextLine();
						DistrictModel dist1 = stateService.getDistrictByName(dist);
						if (dist1 != null) {
							System.out.println("District Found......");
							System.out.print("Enter new Name:");
							String newName = sc.nextLine();
							if (stateService.isUpdateDistrict(state, dist, newName)) {
								System.out.println("District Updated Successfully...............");
							} else {
								System.out.println("District not updated !!!!!!!!!!!");
							}
						} else {
							System.out.println("District not Found !!!!!!!!!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty !!!! cannot update District !!!");
				}
				break;
			case 11:
				sc.nextLine();
				logger.info("Adding City Under District....");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter State Name in which you want to add the city:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach((district) -> System.out
									.println(district.getDistId() + "\t" + district.getDistName()));
							System.out.println("________________________________________\n");
							System.out.print("Enter District Under which you want to add City:");
							String searchDist = sc.nextLine();
							DistrictModel dm = stateService.getDistrictByName(searchDist);
							int stateId = stateService.getStateIdByStateName(state);
							int distId = stateService.getDistIdByDistName(searchDist);
							if (dm != null) {
								System.out.println(
										"District found.................\nStateId:" + stateId + "\tDistId:" + distId);
								System.out.println("________________________________________\n");
								System.out.print("Enter the city name to add under District " + searchDist + ":");
								String cityName = sc.nextLine();
								CityModel cityModel = new CityModel();
								cityModel.setDistId(distId);
								cityModel.setStateId(stateId);
								cityModel.setCityName(cityName);
								if (cityService.addNewCity(cityModel)) {
									System.out.println("City Added Under District " + searchDist);
								} else {
									System.out.println("City Not Added !!!");
								}

							} else {
								System.out.println("Entered District is not present in state " + state);
								System.out.println("Do you want to add district " + searchDist + " to state " + state
										+ "\nIf Yes Please go to case 6");
							}

						} else {
							System.out.println("\nNo districts are present in the given state.");
							System.out.println(
									"Do you want to Add Districts Under Entered State \nIf Yes then Go to case 6 to add single District and case 7 to add bulk district data");
							Thread.sleep(1000);
						}
					} else {
						System.out.println("State not Found in Database !!!!!!!!!!!!");
						System.out.print("Do you Want to Add the State:");
						String answer = sc.nextLine();
						if (answer.equalsIgnoreCase("Yes")) {
							System.out.println(
									stateService.isAddNewState(new StateModel(0, state)) ? "State Added Successfully."
											: "State not added");
						} else {
							System.out.println("State not added......");
						}
					}

				} else {
					System.out.println("No District Found in Given State.............");
				}
				break;
			case 12:
				sc.nextLine();
				logger.info("Displaying All Cities Under District..");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				int cnt = 0;
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt1) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName to show Districts Under that State:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("Show All Districts");
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach(
									(district) -> System.out.println((++distcnt) + "\t" + district.getDistName()));
							System.out.println("________________________________________\n");
							System.out.print("Enter District Name to show Cities Under that District: ");
							String dist = sc.nextLine();
							DistrictModel dists = stateService.getDistrictByName(dist);
							if (dists != null) {
								System.out.println(
										"________________________________________\nShow All Cities Under " + dist);
								Set<CityModel> cities = cityService.getAllCities(dist);
								if (!cities.isEmpty()) {
									cities.forEach((ct) -> System.out.println((++citycnt) + "\t" + ct.getCityName()));
								} else {
									System.out.println("CityMaster is Empty........");
								}
							} else {
								System.out.println("No District Found with Entered name........");
							}
						} else {
							System.out.println("DistrictMaster is Empty !!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty");
				}
				break;
			case 13:
				sc.nextLine();
				logger.info("Deleting City....");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt1) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName to show Districts Under that State:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("Show All Districts");
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach(
									(district) -> System.out.println((++distcnt) + "\t" + district.getDistName()));
							System.out.println("________________________________________\n");
							System.out.print("Enter District Name to show Cities Under that District: ");
							String dist = sc.nextLine();
							int stateId = stateService.getStateIdByStateName(state);
							int distId = stateService.getDistIdByDistName(dist);
							DistrictModel dists = stateService.getDistrictByName(dist);
							if (dists != null) {
								System.out.println("________________________________________\nShow All Cities Under "
										+ dist + " : ");
								Set<CityModel> cities = cityService.getAllCities(dist);
								if (!cities.isEmpty()) {
									cities.forEach((ct) -> System.out.println((++citycnt) + "\t" + ct.getCityName()));
									System.out.println("________________________________________\n");
									System.out.print("Enter City Name in which you:");
									String cityName = sc.nextLine();
									if (cityService.getCityName(cityName) != null) {
										if (cityService.isDeleteCity(cityName, distId, stateId)) {
											System.out.println("City Deleted Successfully.................");
										} else {
											System.out.println("City not Deleted !!!!!!!");
										}
									} else {
										System.out.println("City not found........");
									}
								} else {
									System.out.println("CityMaster is Empty........");
								}
							} else {
								System.out.println("No District Found with Entered name........");
							}
						} else {
							System.out.println("DistrictMaster is Empty !!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty");
				}
				break;
			case 14:
				sc.nextLine();
				logger.info("Adding Ward Under City...");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt1) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName to show Districts Under that State:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("Show All Districts");
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach(
									(district) -> System.out.println((++distcnt) + "\t" + district.getDistName()));
							System.out.println("________________________________________\n");
							System.out.print("Enter District Name to show Cities Under that District: ");
							String dist = sc.nextLine();
							int stateId = stateService.getStateIdByStateName(state);
							int distId = stateService.getDistIdByDistName(dist);
							DistrictModel dists = stateService.getDistrictByName(dist);
							if (dists != null) {
								System.out.println(
										"________________________________________\nShow All Cities Under " + dist);
								Set<CityModel> cities = cityService.getAllCities(dist);
								if (!cities.isEmpty()) {
									cities.forEach((ct) -> System.out.println((++citycnt) + "\t" + ct.getCityName()));
									System.out.println("________________________________________\n");
									System.out.print("Enter City Name in which you want to add the ward:");
									String cityName = sc.nextLine();
									int cityId = cityService.getCityIdByName(cityName, distId, stateId);
									if (cityId > 0) {
										System.out.println("City Found........");
										System.out.print("Enter Ward Name:");
										String wardName = sc.nextLine();
										System.out.print("Enter Ward Pincode:");
										String pinCode = sc.nextLine();
										WardModel wardModel = new WardModel(0, wardName, pinCode);
										wardModel.setCityId(cityId);
										boolean b = cityService.addWard(wardModel);
										if (b) {
											System.out.println("Ward Added Successfully....");
										} else {
											System.out.println("Ward not added !!!");
										}
									} else {
										System.out.println("City not Found !!!");
									}
								} else {
									System.out.println("CityMaster is Empty........");
								}
							} else {
								System.out.println("No District Found with Entered name........");
							}
						} else {
							System.out.println("DistrictMaster is Empty !!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty");
				}
				break;
			case 15:
				sc.nextLine();
				logger.info("Displaying All Wards Under City.....");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt1) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName to show Districts Under that State:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("Show All Districts");
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach(
									(district) -> System.out.println((++distcnt) + "\t" + district.getDistName()));
							System.out.println();
							System.out.print("Enter District Name to show Cities Under that District: ");
							String dist = sc.nextLine();
							int stateId = stateService.getStateIdByStateName(state);
							int distId = stateService.getDistIdByDistName(dist);
							DistrictModel dists = stateService.getDistrictByName(dist);
							if (dists != null) {
								System.out.println(
										"________________________________________\nShow All Cities Under " + dist);
								Set<CityModel> cities = cityService.getAllCities(dist);
								if (!cities.isEmpty()) {
									cities.forEach((ct) -> System.out.println((++citycnt) + "\t" + ct.getCityName()));
									System.out.print("Enter City Name in which you want to display the ward:");
									String cityName = sc.nextLine();
									int cityId = cityService.getCityIdByName(cityName, distId, stateId);
									if (cityId > 0) {
										System.out
												.println("City Found.......\nDisplay all wards under city " + cityName);
										List<WardModel> wards = cityService.getAllWards(cityName);
										System.out.println(
												"________________________________________\nSrno\twardName\tPincode");
										if (!wards.isEmpty()) {
											wards.forEach((w) -> System.out.println(
													(++wcnt) + "\t" + w.getWardName() + "\t" + w.getPinCode()));
										} else {
											System.out.println("No Ward Found !!!!!");
										}
									} else {
										System.out.println("City not Found !!!");
									}
								} else {
									System.out.println("CityMaster is Empty........");
								}
							} else {
								System.out.println("No District Found with Entered name........");
							}
						} else {
							System.out.println("DistrictMaster is Empty !!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty");
				}
				break;
			case 16:
				sc.nextLine();
				logger.info("Adding Amenity....");
				System.out.println("________________________________________\n");
				System.out.print("Enter Amenity to Add:");
				String amenity = sc.nextLine();
				System.out.print("Enter Amenity Price:");
				AmenityModel amodel = new AmenityModel(0, amenity, sc.nextInt());
				if (amenityService.addNewAmenity(amodel)) {
					System.out.println("Amenity Added Successfully.....");
				} else {
					System.out.println("Amenity not added !!!!!!");
				}
				break;
			case 17:
				sc.nextLine();
				logger.info("Adding Property....");
				System.out.println("________________________________________\nShow All States");
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt1) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName to show Districts Under that State:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("Show All Districts");
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach(
									(district) -> System.out.println((++distcnt) + "\t" + district.getDistName()));
							System.out.println();
							System.out.print("Enter District Name to show Cities Under that District: ");
							String dist = sc.nextLine();
							int stateId = stateService.getStateIdByStateName(state);
							int distId = stateService.getDistIdByDistName(dist);
							DistrictModel dists = stateService.getDistrictByName(dist);
							if (dists != null) {
								System.out.println(
										"________________________________________\nShow All Cities Under " + dist);
								Set<CityModel> cities = cityService.getAllCities(dist);
								if (!cities.isEmpty()) {
									cities.forEach((ct) -> System.out.println((++citycnt) + "\t" + ct.getCityName()));
									System.out.print("Enter City Name in which you want to display the ward:");
									String cityName = sc.nextLine();
									int cityId = cityService.getCityIdByName(cityName, distId, stateId);
									if (cityId > 0) {
										System.out.println("City Found.....\nDisplay all wards under city " + cityName);
										List<WardModel> wards = cityService.getAllWards(cityName);
										System.out.println(
												"________________________________________\nSrno\tWard\tPincode");
										if (!wards.isEmpty()) {
											wards.forEach((w) -> System.out.println(
													(++wcnt) + "\t" + w.getWardName() + "\t" + w.getPinCode()));
											System.out.println("________________________________________\n");
											System.out
													.print("Enter WardName under which you want to add the property:");
											String wname = sc.nextLine();
											System.out.print("Enter Pincode:");
											String pinCode = sc.nextLine();
											int wid = cityService.getWardIdByName(wname, cityId, pinCode);
											if (wid > 0) {
												System.out.println();
												System.out.print("Enter Property Name:");
												String property = sc.nextLine();
												System.out.print("Enter Address:");
												String add = sc.nextLine();
												System.out.print("Enter Property Price:");
												int price = sc.nextInt();
												System.out.print("Enter Area in sqaure feet:");
												int area = sc.nextInt();
												sc.nextLine();
												WardModel wmodel = new WardModel();
												wmodel.setWardId(wid);
												wmodel.setWardName(wname);
												System.out.println("Select Amenities......................");
												List<AmenityModel> amenityList = amenityService.getAllAmenities();
												amenityList.forEach((am) -> System.out
														.println(am.getAmenityId() + "\t" + am.getAmenityName()));
												List<AmenityModel> ameList = new ArrayList<AmenityModel>();
												while (true) {
													System.out.print("Enter Amenity Id:");
													int ameId = sc.nextInt();
													sc.nextLine();
													System.out.print("Enter Amenity:");
													String amenityName = sc.nextLine();
													System.out.print("Enter Amenity Price:");
													int amePrice = sc.nextInt();
													// int ameId = amenityService.getAmenityIdByname(amenityName);
													AmenityModel am = new AmenityModel(ameId, amenityName, amePrice);
													ameList.add(am);
													sc.nextLine();
													System.out.print("Do you want to add more amenities:");
													String msg = sc.nextLine();
													if (msg.equalsIgnoreCase("No")) {
														break;
													}
												}
												PropertyModel pmodel = new PropertyModel(wmodel, 0, property, add,
														price, area, ameList);
												// boolean b=amenityService.addNewProperty(pmodel);
												if (amenityService.addNewProperty(pmodel)) {
													System.out.println("Property Added......");
												} else {
													System.out.println("Property not added !!");
												}
											} else {
												System.out.println("Ward Id Not Found !!!!!!!!");
											}
										} else {
											System.out.println("WardMaster is Empty !!!!!");
										}
									} else {
										System.out.println("City not Found !!!");
									}
								} else {
									System.out.println("CityMaster is Empty........");
								}
							} else {
								System.out.println("No District Found with Entered name........");
							}
						} else {
							System.out.println("DistrictMaster is Empty !!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty");
				}
				break;
			case 18:
				logger.info("Adding Property....");
				System.out.println("________________________________________\nShow All States");
				sc.nextLine();
				o = stateService.getAllStates();
				if (o.isPresent()) {
					System.out.println("SrNo\tStateName");
					o.get().forEach((state1) -> System.out.println((++cnt1) + "\t" + state1.getStateName()));
					System.out.println("________________________________________\n");
					System.out.print("Enter StateName to show Districts Under that State:");
					state = sc.nextLine();
					StateModel st = stateService.getStateName(state);
					if (st != null) {
						System.out.println("Show All Districts");
						Set<DistrictModel> districts = stateService.getAllDistricts(state);
						if (!districts.isEmpty()) {
							System.out.println(
									"________________________________________\nShow District Names Under " + state);
							districts.forEach(
									(district) -> System.out.println((++distcnt) + "\t" + district.getDistName()));
							System.out.println();
							System.out.print("Enter District Name to show Cities Under that District: ");
							String dist = sc.nextLine();
							int stateId = stateService.getStateIdByStateName(state);
							int distId = stateService.getDistIdByDistName(dist);
							DistrictModel dists = stateService.getDistrictByName(dist);
							if (dists != null) {
								System.out.println(
										"________________________________________\nShow All Cities Under " + dist);
								Set<CityModel> cities = cityService.getAllCities(dist);
								if (!cities.isEmpty()) {
									cities.forEach((ct) -> System.out.println((++citycnt) + "\t" + ct.getCityName()));
									System.out.print("Enter City Name in which you want to display the ward:");
									String cityName = sc.nextLine();
									int cityId = cityService.getCityIdByName(cityName, distId, stateId);
									if (cityId > 0) {
										System.out.println("City Found.....\nDisplay all wards under city " + cityName);
										List<WardModel> wards = cityService.getAllWards(cityName);
										System.out.println(
												"________________________________________\nSrno\tWard\tPincode");
										if (!wards.isEmpty()) {
											wards.forEach((w) -> System.out.println(
													(++wcnt) + "\t" + w.getWardName() + "\t" + w.getPinCode()));
											System.out.println("________________________________________\n");
											System.out
													.print("Enter WardName under which you want to add the property:");
											String wname = sc.nextLine();
											System.out.print("Enter Pincode:");
											String pinCode = sc.nextLine();
											int wid = cityService.getWardIdByName(wname, cityId, pinCode);
											if (wid > 0) {
												int meanOfX = predService.getMeanOfX(wid);
												int meanOfY = predService.getMeanOfY(wid);												
												int m = (predService.getProdOfDevOfXY(wid)) / (predService.getSquareOfDevOfX(wid));
												int interCept = meanOfY - (m * meanOfX);
												System.out.print("Enter Area in Sq.Feet:");
												int area = sc.nextInt();
												int predictedPrice = (m * area) + interCept;
												System.out.println(
														"Predicted Price for The Property is:" + predictedPrice);
											} else {
												System.out.println("Ward Id Not Found !!!!!!!!");
											}
										} else {
											System.out.println("WardMaster is Empty !!!!!");
										}
									} else {
										System.out.println("City not Found !!!");
									}
								} else {
									System.out.println("CityMaster is Empty........");
								}
							} else {
								System.out.println("No District Found with Entered name........");
							}
						} else {
							System.out.println("DistrictMaster is Empty !!!!");
						}
					} else {
						System.out.println("State Not Found !!!");
					}
				} else {
					System.out.println("StateMaster is Empty");
				}
				break;
			default:
				System.out.println("WRONG CHOICE ENTERED !!!!!! PLEASE ENTER VALID CHOICE FROM GIVEN MENU");
			}
		} while (true);
	}

	private static void showMenu() {
		System.out.println();
		logger.debug("Displaying Menu");
		System.out.println("*****************MENU*****************");
		System.out.println("0:EXIT");
		System.out.println("1:ADD NEW STATE");
		System.out.println("2:VIEW ALL STATES");
		System.out.println("3:SEARCH STATE");
		System.out.println("4:DELETE STATE BY ID");
		System.out.println("5:UPDATE STATE BY ID");
		System.out.println("6:ADD DISTRICT UNDER STATE");
		System.out.println("7:ADD BULK DATA OF DISTRICT UNDER STATE");
		System.out.println("8:VIEW STATEVISE DISTRICT");
		System.out.println("9:DELETE DISTRICT");
		System.out.println("10:UPDATE DISTRICT");
		System.out.println("11:ADD NEW CITY UNDER DISTRICT");
		System.out.println("12:VIEW ALL CITIES UNDER DISTRICT");
		System.out.println("13:DELETE CITY");
		System.out.println("14:ADD WARD UNDER CITY");
		System.out.println("15:VIEW ALL WARDS UNDER CITY");
		System.out.println("16:ADD AMENITY");
		System.out.println("17:ADD PROPERTY");
		System.out.println("18:PREDICTION LOGIC");
		System.out.println("**************************************\n");
	}
}
