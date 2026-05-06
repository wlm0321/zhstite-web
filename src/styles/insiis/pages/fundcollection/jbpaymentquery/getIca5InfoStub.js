//ODA Generated JavaScript Stub for JbPaymentQueryVS.java.getIca5Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getIca5InfoStub.js"></script>
function getIca5Info(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/jbpaymentquery/GetIca5InfoAction.do?method=getIca5Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

