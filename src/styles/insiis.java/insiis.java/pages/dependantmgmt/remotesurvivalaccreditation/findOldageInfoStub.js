//ODA Generated JavaScript Stub for RemoteSurvivalAccreditationVS.java.findOldageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOldageInfoStub.js"></script>
function findOldageInfo(aaz001,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/remotesurvivalaccreditation/FindOldageInfoAction.do?method=findOldageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

