/**
 * This Source Code Form is subject to the terms of the Mozilla Public License,
 * v. 2.0. If a copy of the MPL was not distributed with this file, You can
 * obtain one at http://mozilla.org/MPL/2.0/. OpenMRS is also distributed under
 * the terms of the Healthcare Disclaimer located at http://openmrs.org/license.
 *
 * Copyright (C) OpenMRS Inc. OpenMRS is a registered trademark and the OpenMRS
 * graphic logo is a trademark of OpenMRS Inc.
 */
package org.openmrs.test;

import org.openmrs.Patient;
import org.openmrs.Person;
import org.openmrs.PersonName;
import org.openmrs.User;
import org.openmrs.api.context.Context;
import org.openmrs.test.jupiter.BaseContextSensitiveTest;

/**
 * Utility class for common test data creation patterns
 */
public class TestDataHelper {
	
	/**
	 * Load standard test dataset
	 * 
	 * @param test the test instance to execute dataset on
	 */
	public static void loadStandardDataset(BaseContextSensitiveTest test) {
		test.executeDataSet("org/openmrs/include/standardTestDataset.xml");
	}
	
	/**
	 * Create a test user with standard pattern
	 * 
	 * @param username the username for the new user
	 * @param password the password for the new user
	 * @return the created user
	 */
	public static User createTestUser(String username, String password) {
		User user = new User();
		user.setUsername(username);
		user.setSystemId(username + "_system");
		
		Person person = new Person();
		PersonName name = new PersonName();
		name.setGivenName("Test");
		name.setFamilyName("User");
		person.addName(name);
		user.setPerson(person);
		
		return Context.getUserService().createUser(user, password);
	}
	
	/**
	 * Create a test patient with standard pattern
	 * 
	 * @return the created patient
	 */
	public static Patient createTestPatient() {
		Patient patient = new Patient();
		
		PersonName name = new PersonName();
		name.setGivenName("Test");
		name.setFamilyName("Patient");
		patient.addName(name);
		
		return Context.getPatientService().savePatient(patient);
	}
}
