//ODA Generated JavaScript Stub for OldAccountCheckVS.java.getAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAccountInfoStub.js"></script>
function getAccountInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldaccountcheck/GetAccountInfoAction.do?method=getAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

