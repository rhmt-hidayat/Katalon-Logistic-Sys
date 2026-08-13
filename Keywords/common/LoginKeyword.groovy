package common

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

public class LoginKeyword {
	@Keyword
	def inputPin(String pin){
		
//		assert pin.length() == 6 : "PIN harus terdiri dari 6 digit"
		if(pin == null || pin.length() != 6) {
			throw new IllegalArgumentException(
				"PIN harus terdiri dari 6 digit."
			)
		}

        List<TestObject> pinFields = [
            findTestObject("Login/txt_PIN_1"),
            findTestObject("Login/txt_PIN_2"),
            findTestObject("Login/txt_PIN_3"),
            findTestObject("Login/txt_PIN_4"),
            findTestObject("Login/txt_PIN_5"),
            findTestObject("Login/txt_PIN_6")
        ]

        for(int i=0; i<pin.length(); i++) {
            WebUI.setText(pinFields[i], pin.charAt(i).toString())
        }
	}
}
