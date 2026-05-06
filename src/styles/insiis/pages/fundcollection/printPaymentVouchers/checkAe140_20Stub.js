//ODA Generated JavaScript Stub for OldAgeElementVS.java.checkAe140_20
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAe140_20Stub.js"></script>
function checkAe140_20(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/printPaymentVouchers/CheckAe140_20Action.do?method=checkAe140_20',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

