//ODA Generated JavaScript Stub for TerminationPaymentVS.java.getAaz159
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz159Stub.js"></script>
function getAaz159(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/terminationpayment/GetAaz159Action.do?method=getAaz159',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

