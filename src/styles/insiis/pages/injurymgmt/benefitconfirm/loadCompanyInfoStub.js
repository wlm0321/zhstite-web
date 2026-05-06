//ODA Generated JavaScript Stub for BenefitConfirmVS.java.loadCompanyInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadCompanyInfoStub.js"></script>
function loadCompanyInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/benefitconfirm/LoadCompanyInfoAction.do?method=loadCompanyInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

