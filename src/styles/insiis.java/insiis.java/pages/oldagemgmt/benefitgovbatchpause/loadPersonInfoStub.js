//ODA Generated JavaScript Stub for BenefitGovBatchPauseVS.java.loadPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadPersonInfoStub.js"></script>
function loadPersonInfo(aaz001,aaa036,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aaa036 = aaa036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitgovbatchpause/LoadPersonInfoAction.do?method=loadPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

