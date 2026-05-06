//ODA Generated JavaScript Stub for OldAgeElementVS.java.loadAzz001Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadAzz001InfoStub.js"></script>
function loadAzz001Info(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/printPaymentVouchers/LoadAzz001InfoAction.do?method=loadAzz001Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

