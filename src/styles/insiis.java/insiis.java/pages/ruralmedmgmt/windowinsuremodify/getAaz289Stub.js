//ODA Generated JavaScript Stub for WindowInsureModifyVS.java.getAaz289
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz289Stub.js"></script>
function getAaz289(eaz090,eae049,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz090 = eaz090;
  ODA_TRANSMIT_OBJECT.eae049 = eae049;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmedmgmt/windowinsuremodify/GetAaz289Action.do?method=getAaz289',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

