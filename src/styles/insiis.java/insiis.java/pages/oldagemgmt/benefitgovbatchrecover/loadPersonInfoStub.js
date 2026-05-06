//ODA Generated JavaScript Stub for BenefitGovBatchRecoverVS.java.loadPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadPersonInfoStub.js"></script>
function loadPersonInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitgovbatchrecover/LoadPersonInfoAction.do?method=loadPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

