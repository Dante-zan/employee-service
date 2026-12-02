package com.invex.employees.constants;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EmployeeTestConstants {

	public static final String EMPLOYEES_BASE_PATH = "/api/v1/employees";
	public static final String EMPLOYEES_BY_ID_PATH = "/api/v1/employees/{id}";
	public static final String EMPLOYEES_SEARCH_PATH = "/api/v1/employees/search";
	public static final String PARAM_NAME = "name";
	public static final String MOCK_USER_ADMIN = "admin";

	public static final String FIRST_NAME_JUAN = "Juan";
	public static final String FIRST_NAME_JUAN_UPDATED = "Juan Updated";
	public static final String MIDDLE_NAME_CARLOS = "Carlos";
	public static final String LAST_NAME_PEREZ = "Perez";
	public static final String SECOND_LAST_NAME_LOPEZ = "Lopez";

	public static final String FIRST_NAME_CARLOS = "Carlos";
	public static final String MIDDLE_NAME_ALBERTO = "Alberto";
	public static final String LAST_NAME_MENDOZA = "Mendoza";
	public static final String SECOND_LAST_NAME_RUIZ = "Ruiz";

	public static final String FIRST_NAME_LAURA = "Laura";
	public static final String LAST_NAME_GOMEZ_ACCENT = "Gómez";
	public static final String SECOND_LAST_NAME_PEREZ_ACCENT = "Pérez";

	public static final String FIRST_NAME_ANA = "Ana";
	public static final String MIDDLE_NAME_SOFIA = "Sofia";
	public static final String MIDDLE_NAME_SOFIA_ACCENT = "Sofía";
	public static final String LAST_NAME_LOPEZ = "Lopez";
	public static final String LAST_NAME_LOPEZ_ACCENT = "López";
	public static final String SECOND_LAST_NAME_DIAZ_ACCENT = "Díaz";
	public static final String SECOND_LAST_NAME_GOMEZ = "Gomez";

	public static final String GENDER_MALE = "MASCULINO";
	public static final String GENDER_MALE_LOWER = "masculino";
	public static final String GENDER_FEMALE = "FEMENINO";

	public static final String POSITION_DEVELOPER = "Developer";
	public static final String POSITION_SENIOR_DEVELOPER = "Senior Developer";
	public static final String POSITION_CLOUD_ARCHITECT = "Arquitecto Cloud";
	public static final String POSITION_DEVSECOPS = "Analista DevSecOps";
	public static final String POSITION_TECH_LEAD = "Tech Lead";
	public static final String POSITION_DEVELOPER_ES = "Desarrollador";
	public static final String POSITION_PRINCIPAL_ARCHITECT = "Principal Architect";
	public static final String POSITION_BACKEND_DEV_ES = "Desarrolladora Backend";

	public static final String EMPTY_STRING = "";
	public static final String BLANK_STRING = "   ";

	public static final String JSON_SIZE = "$.size()";
	public static final String JSON_ID = "$.id";
	public static final String JSON_FIRST_NAME = "$.firstName";
	public static final String JSON_POSITION = "$.position";
	public static final String JSON_ITEM_0_ID = "$[0].id";
	public static final String JSON_ITEM_0_FIRST_NAME = "$[0].firstName";

	public static final long EMPLOYEE_ID_1 = 1L;
	public static final long EMPLOYEE_ID_10 = 10L;
	public static final long EMPLOYEE_ID_NOT_FOUND = 99L;

	public static final int AGE_28 = 28;
	public static final int AGE_29 = 29;
	public static final int AGE_30 = 30;
	public static final int AGE_32 = 32;
	public static final int AGE_33 = 33;
	public static final int AGE_INVALID_UNDERAGE = 15;
	public static final int AGE_INVALID_OVERAGE = 120;

	public static final int EXPECTED_LIST_SIZE_1 = 1;
	public static final int EXPECTED_INVOCATIONS_ONCE = 1;
	public static final int LIST_FIRST_INDEX = 0;
	public static final int DAYS_TO_ADD_FUTURE = 5;

	public static final int YEAR_1994 = 1994;
	public static final int YEAR_1996 = 1996;
	public static final int YEAR_1997 = 1997;
	public static final int YEAR_1998 = 1998;
	public static final int YEAR_2026 = 2026;

	public static final int MONTH_MARCH = 3;
	public static final int MONTH_MAY = 5;
	public static final int MONTH_AUGUST = 8;
	public static final int MONTH_NOVEMBER = 11;

	public static final int DAY_10 = 10;
	public static final int DAY_15 = 15;
	public static final int DAY_20 = 20;
	public static final int DAY_27 = 27;

	public static final int HOUR_10 = 10;
	public static final int MINUTE_0 = 0;
	public static final int SECOND_0 = 0;

}
