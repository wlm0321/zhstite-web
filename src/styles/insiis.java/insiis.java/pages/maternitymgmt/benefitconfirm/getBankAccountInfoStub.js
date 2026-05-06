//ODA Generated JavaScript Stub for MaternityBenefitConfirmVS.java.getBankAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
function getBankAccountInfo(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/GetBankAccountInfoAction.do?method=getBankAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

