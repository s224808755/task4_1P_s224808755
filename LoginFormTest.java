package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters; 

@FixMethodOrder(MethodSorters.NAME_ASCENDING)

/**
 * Tests functions in LoginForm.
 * @author Ahsan Habib
 */
public class LoginFormTest 
{

	@Test
	public void testStudentIdentity() {
		String studentId = "224808755";
		Assert.assertNotNull("Student ID is null", studentId);
		System.out.println("Student ID: " + studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Ankush Kumar";
		Assert.assertNotNull("Student name is null", studentName);
		System.out.println("Student Name: " + studentName);
	}
	
	@Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode()
    {
		LoginStatus status = LoginForm.login(null, null);
		Assert.assertTrue( status.isLoginSuccess() == false );
    }
	
	
	
	 @BeforeClass
	    public static void displayStudentInfo() {
	        System.out.println("╔════════════════════════════════════════════════════════════╗");
	        System.out.println("║           SIT707 - WEEK 4 - DECISION TABLE TESTING         ║");
	        System.out.println("╠════════════════════════════════════════════════════════════╣");
	        System.out.println("║  Student ID: 224808755                                     ║");
	        System.out.println("║  Student Name: Ankush Kumar                                ║");
	        System.out.println("╚════════════════════════════════════════════════════════════╝");
	        System.out.println();
	        System.out.println("Starting Decision Table Tests...");
	        System.out.println("================================================================");
	        System.out.println();
	        
	 }
	
	/*
	 * Write more test functions below.
	 */

	
	
	 // ============================================================
    // DECISION TABLE TEST CASES
    // Based on the decision table with Username, Password, Validation Code
    // ============================================================
    
	/**
	 * LoginForm Test Class using Decision Table Testing
	 * 
	 * DECISION TABLE:
	 * ==============
	 * 
	 * +------+----------+----------+-----------------+-------------------+---------------------+
	 * | Rule | Username | Password | Validation Code | Expected Login    | Expected Validation |
	 * +------+----------+----------+-----------------+-------------------+---------------------+
	 * | 1    | Empty    | Empty    | Don't Care      | FAIL - Empty User | N/A                 |
	 * | 2    | Empty    | Wrong    | Don't Care      | FAIL - Empty User | N/A                 |
	 * | 3    | Empty    | Correct  | Don't Care      | FAIL - Empty User | N/A                 |
	 * | 4    | Wrong    | Empty    | Don't Care      | FAIL - Empty Pass | N/A                 |
	 * | 5    | Wrong    | Wrong    | Don't Care      | FAIL - Mismatch   | N/A                 |
	 * | 6    | Wrong    | Correct  | Don't Care      | FAIL - Mismatch   | N/A                 |
	 * | 7    | Correct  | Empty    | Don't Care      | FAIL - Empty Pass | N/A                 |
	 * | 8    | Correct  | Wrong    | Don't Care      | FAIL - Mismatch   | N/A                 |
	 * | 9    | Correct  | Correct  | Empty           | SUCCESS           | FAIL - Empty Code   |
	 * | 10   | Correct  | Correct  | Wrong           | SUCCESS           | FAIL - Wrong Code   |
	 * | 11   | Correct  | Correct  | Correct         | SUCCESS           | SUCCESS             |
	 * +------+----------+----------+-----------------+-------------------+---------------------+
	 * 
	 *
	 */
    
   
	
	
	 // ---------- RULE 1: Empty Username, Empty Password ----------
    @Test
    public void c_testRule1_EmptyUsername_EmptyPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 1: Empty Username, Empty Password  │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login(null, null);
        
        System.out.println("Input: username=null, password=null");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Empty Username");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 2: Empty Username, Wrong Password ----------
    @Test
    public void d_testRule2_EmptyUsername_WrongPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 2: Empty Username, Wrong Password   │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login(null, "wrongpass");
        
        System.out.println("Input: username=null, password=wrongpass");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Empty Username");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 3: Empty Username, Correct Password ----------
    @Test
    public void e_testRule3_EmptyUsername_CorrectPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 3: Empty Username, Correct Password │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login(null, "ahsan_pass");
        
        System.out.println("Input: username=null, password=ahsan_pass");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Empty Username");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 4: Wrong Username, Empty Password ----------
    @Test
    public void f_testRule4_WrongUsername_EmptyPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 4: Wrong Username, Empty Password   │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("wronguser", null);
        
        System.out.println("Input: username=wronguser, password=null");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Empty Password", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Empty Password");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 5: Wrong Username, Wrong Password ----------
    @Test
    public void g_testRule5_WrongUsername_WrongPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 5: Wrong Username, Wrong Password   │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("wronguser", "wrongpass");
        
        System.out.println("Input: username=wronguser, password=wrongpass");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Credential mismatch");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 6: Wrong Username, Correct Password ----------
    @Test
    public void h_testRule6_WrongUsername_CorrectPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 6: Wrong Username, Correct Password │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("wronguser", "ahsan_pass");
        
        System.out.println("Input: username=wronguser, password=ahsan_pass");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Credential mismatch");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 7: Correct Username, Empty Password ----------
    @Test
    public void i_testRule7_CorrectUsername_EmptyPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 7: Correct Username, Empty Password │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("ahsan", null);
        
        System.out.println("Input: username=ahsan, password=null");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Empty Password", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Empty Password");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 8: Correct Username, Wrong Password ----------
    @Test
    public void j_testRule8_CorrectUsername_WrongPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 8: Correct Username, Wrong Password │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("ahsan", "wrongpass");
        
        System.out.println("Input: username=ahsan, password=wrongpass");
        System.out.println("Output: " + status);
        
        Assert.assertFalse("Login should FAIL", status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getErrorMsg());
        
        System.out.println(" Expected: FAIL - Credential mismatch");
        System.out.println(" Actual: " + status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 9: Correct Credentials, Empty Code ----------
    @Test
    public void k_testRule9_CorrectCredentials_EmptyCode() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 9: Correct Credentials, Empty Code  │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus loginStatus = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("Step 1 - Login: " + loginStatus);
        
        Assert.assertTrue("Login should SUCCEED", loginStatus.isLoginSuccess());
        
        String validationCode = loginStatus.getErrorMsg();
        System.out.println("Step 2 - Validation Code: " + validationCode);
        Assert.assertEquals("123456", validationCode);
        
        boolean isValidNull = LoginForm.validateCode(null);
        boolean isValidEmpty = LoginForm.validateCode("");
        
        System.out.println("Step 3 - Validate with null: " + isValidNull);
        System.out.println("Step 3 - Validate with empty: " + isValidEmpty);
        
        Assert.assertFalse("Null code should be INVALID", isValidNull);
        Assert.assertFalse("Empty code should be INVALID", isValidEmpty);
        
        System.out.println(" Expected: Login SUCCESS, Validation FAIL");
        System.out.println(" Actual: Login=" + loginStatus.isLoginSuccess() + 
                          ", Validation=" + isValidNull);
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 10: Correct Credentials, Wrong Code ----------
    @Test
    public void l_testRule10_CorrectCredentials_WrongCode() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 10: Correct Credentials, Wrong Code │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus loginStatus = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("Step 1 - Login: " + loginStatus);
        
        Assert.assertTrue("Login should SUCCEED", loginStatus.isLoginSuccess());
        
        boolean isValidWrong1 = LoginForm.validateCode("wrongcode");
        boolean isValidWrong2 = LoginForm.validateCode("999999");
        
        System.out.println("Step 2 - Validate with 'wrongcode': " + isValidWrong1);
        System.out.println("Step 2 - Validate with '999999': " + isValidWrong2);
        
        Assert.assertFalse("Wrong code should be INVALID", isValidWrong1);
        Assert.assertFalse("Wrong code should be INVALID", isValidWrong2);
        
        System.out.println(" Expected: Login SUCCESS, Validation FAIL");
        System.out.println(" Actual: Login=" + loginStatus.isLoginSuccess() + 
                          ", Validation=" + isValidWrong1);
        System.out.println(" TEST PASSED\n");
    }
    
    // ---------- RULE 11: Correct Credentials, Correct Code ----------
    @Test
    public void m_testRule11_CorrectCredentials_CorrectCode() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ RULE 11: Correct Credentials, Correct Code│");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus loginStatus = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("Step 1 - Login: " + loginStatus);
        
        Assert.assertTrue("Login should SUCCEED", loginStatus.isLoginSuccess());
        
        String correctCode = loginStatus.getErrorMsg();
        System.out.println("Step 2 - Correct Code: " + correctCode);
        Assert.assertEquals("123456", correctCode);
        
        boolean isValid = LoginForm.validateCode(correctCode);
        System.out.println("Step 3 - Validate with correct code: " + isValid);
        
        Assert.assertTrue("Correct code should be VALID", isValid);
        
        System.out.println(" Expected: Login SUCCESS, Validation SUCCESS");
        System.out.println(" Actual: Login=" + loginStatus.isLoginSuccess() + 
                          ", Validation=" + isValid);
        System.out.println(" TEST PASSED\n");
    }
    
    // ============================================================
    // PART 3: EDGE CASE TESTS (Run Last)
    // ============================================================
    
    @Test
    public void n_testEdgeCase_EmptyStringUsername() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ EDGE CASE: Empty String Username         │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("", "ahsan_pass");
        System.out.println("Input: username='', password=ahsan_pass");
        System.out.println("Output: " + status);
        
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    @Test
    public void o_testEdgeCase_EmptyStringPassword() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ EDGE CASE: Empty String Password         │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus status = LoginForm.login("ahsan", "");
        System.out.println("Input: username=ahsan, password=''");
        System.out.println("Output: " + status);
        
        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Password", status.getErrorMsg());
        System.out.println(" TEST PASSED\n");
    }
    
    @Test
    public void p_testEdgeCase_ValidateCodeNull() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ EDGE CASE: Validate Code with Null       │");
        System.out.println("└─────────────────────────────────────────┘");
        
        boolean isValid = LoginForm.validateCode(null);
        System.out.println("Input: code=null");
        System.out.println("Output: " + isValid);
        
        Assert.assertFalse("Null code should be invalid", isValid);
        System.out.println(" TEST PASSED\n");
    }
    
    @Test
    public void q_testEdgeCase_CompleteSuccessFlow() {
        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│ EDGE CASE: Complete Success Flow         │");
        System.out.println("└─────────────────────────────────────────┘");
        
        LoginStatus loginStatus = LoginForm.login("ahsan", "ahsan_pass");
        System.out.println("1. Login: " + loginStatus);
        
        Assert.assertTrue("Login should succeed", loginStatus.isLoginSuccess());
        
        String code = loginStatus.getErrorMsg();
        System.out.println("2. Received code: " + code);
        
        boolean isValid = LoginForm.validateCode(code);
        System.out.println("3. Validate code: " + isValid);
        
        Assert.assertTrue("Validation should succeed", isValid);
        System.out.println(" Complete flow successful!\n");
    }
}