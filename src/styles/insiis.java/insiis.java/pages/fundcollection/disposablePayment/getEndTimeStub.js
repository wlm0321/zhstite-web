//ODA Generated JavaScript Stub for disposablePaymentVS.java.getEndTime
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEndTimeStub.js"></script>
function getEndTime(aac006,add_months,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.add_months = add_months;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/disposablePayment/GetEndTimeAction.do?method=getEndTime',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

