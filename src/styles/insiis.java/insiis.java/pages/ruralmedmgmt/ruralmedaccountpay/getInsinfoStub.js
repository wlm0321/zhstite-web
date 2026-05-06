//ODA Generated JavaScript Stub for RuralMedAccountPayVS.java.getInsinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsinfoStub.js"></script>
function getInsinfo(aac001,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/ruralmedaccountpay/GetInsinfoAction.do?method=getInsinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

