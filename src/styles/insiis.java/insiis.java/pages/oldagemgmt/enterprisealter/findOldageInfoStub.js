//ODA Generated JavaScript Stub for EnterprisealterVS.java.findOldageInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOldageInfoStub.js"></script>
function findOldageInfo(aaz001,aac001,param1,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisealter/FindOldageInfoAction.do?method=findOldageInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

