import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.callTestCase(findTestCase('Login/TC_Login_Global'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('POS/Create/menu_POS'))

WebUI.click(findTestObject('POS/Create/lnk_Input Credit'))

WebUI.verifyElementText(findTestObject('POS/Create/lbl_Transaksi Entri POS Credit'), 'Transaksi Entri POS Credit')

WebUI.verifyElementVisible(findTestObject('POS/Create/div_Form Entri Credit'))

WebUI.selectOptionByValue(findTestObject('POS/Create/select_product_code'), 'UDR', false)

WebUI.selectOptionByValue(findTestObject('POS/Create/select_service_type_code'), 'UDRREG', false)

WebUI.setText(findTestObject('POS/Create/txt_Cari Asal Berdasarkan Kecamatan _ Kota'), 'Jaka')

WebUI.mouseOver(findTestObject('POS/Create/li_AutocompleteOrigin'))

WebUI.click(findTestObject('POS/Create/li_AutocompleteOrigin'))

WebUI.setText(findTestObject('POS/Create/txt_Cari Tujuan Berdasarkan Kecamatan _ Kota'), 'Jakarta')

WebUI.mouseOver(findTestObject('POS/Create/li_AutocompleteDestination'))

WebUI.click(findTestObject('POS/Create/li_AutocompleteDestination'))

WebUI.selectOptionByValue(findTestObject('POS/Create/select_shipment_type_code'), 'SHTPC', false)

WebUI.setText(findTestObject('POS/Create/td_item_koli'), '1')

WebUI.setText(findTestObject('POS/Create/td_item_berat'), '1')

WebUI.setText(findTestObject('POS/Create/td_item_panjang'), '1')

WebUI.setText(findTestObject('POS/Create/td_item_lebar'), '1')

WebUI.setText(findTestObject('POS/Create/td_item_tinggi'), '1')

WebUI.click(findTestObject('POS/Create/button_save'))

WebUI.verifyElementClickable(findTestObject('POS/Create/td_assert_koli'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementClickable(findTestObject('POS/Create/td_assert_kilo'), FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('POS/Create/txt_Cari Pengirim'), 'jaka')

WebUI.click(findTestObject('POS/Create/div_AutocompleteSender'))

WebUI.click(findTestObject('POS/Create/txt_shipper_code'))

WebUI.setText(findTestObject('POS/Create/txt_Cari Penerima'), 'jaka')

WebUI.mouseOver(findTestObject('POS/Create/div_AutocompleteReceiver'))

WebUI.click(findTestObject('POS/Create/div_AutocompleteReceiver'))

WebUI.click(findTestObject('POS/Create/btn_save'))

WebUI.click(findTestObject('POS/Create/popup_Origin _ Destinasi _ Service yang dipilih tida'))

WebUI.closeBrowser()

