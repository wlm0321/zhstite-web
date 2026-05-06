//ODA Generated JavaScript Stub for PersoninsurerulesVS.java.getEzd001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEzd001Stub.js"></script>
function getEzd001(aaz289,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetEzd001Action.do?method=getEzd001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

