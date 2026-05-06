//ODA Generated JavaScript Stub for RemoteSurvivalPrintVS.java.findOldageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOldageInfoStub.js"></script>
function findOldageInfo(aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/remotesurvivalprint/FindOldageInfoAction.do?method=findOldageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

