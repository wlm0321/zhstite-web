//ODA Generated JavaScript Stub for BenefitAdjustVS.java.getBankAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
function getBankAccountInfo(aaz001,eae003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjust/GetBankAccountInfoAction.do?method=getBankAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

