//ODA Generated JavaScript Stub for RemotesurvivalaccreditationVS.java.findOldageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOldageInfoStub.js"></script>
function findOldageInfo(aae001,eae003,eab009,eab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.eab030 = eab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/remotesurvivalaccreditation/FindOldageInfoAction.do?method=findOldageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

