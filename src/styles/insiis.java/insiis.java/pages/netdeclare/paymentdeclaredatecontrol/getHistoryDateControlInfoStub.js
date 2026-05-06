//ODA Generated JavaScript Stub for PaymentDeclareDateControlVS.java.getHistoryDateControlInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHistoryDateControlInfoStub.js"></script>
function getHistoryDateControlInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/paymentdeclaredatecontrol/GetHistoryDateControlInfoAction.do?method=getHistoryDateControlInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

