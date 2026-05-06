//ODA Generated JavaScript Stub for AccountPaymentVS.java.getEab025
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEab025Stub.js"></script>
function getEab025(ead001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/accountpayment/GetEab025Action.do?method=getEab025',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

