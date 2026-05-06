//ODA Generated JavaScript Stub for SurvivalRegVS.java.findPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonInfoStub.js"></script>
function findPersonInfo(aac001,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/survivalreg/FindPersonInfoAction.do?method=findPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

