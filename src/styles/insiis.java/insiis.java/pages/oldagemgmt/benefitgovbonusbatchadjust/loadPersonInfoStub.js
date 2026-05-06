//ODA Generated JavaScript Stub for BenefitGovBonusBatchVS.java.loadPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadPersonInfoStub.js"></script>
function loadPersonInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitgovbonusbatchadjust/LoadPersonInfoAction.do?method=loadPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

