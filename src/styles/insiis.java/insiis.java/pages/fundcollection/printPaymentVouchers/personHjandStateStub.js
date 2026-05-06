//ODA Generated JavaScript Stub for OldAgeElementVS.java.personHjandState
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="personHjandStateStub.js"></script>
function personHjandState(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/printPaymentVouchers/PersonHjandStateAction.do?method=personHjandState',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

