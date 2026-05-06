//ODA Generated JavaScript Stub for AccountPaymentVS.java.chechEae051
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="chechEae051Stub.js"></script>
function chechEae051(eae051,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae051 = eae051;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/accountpayment/ChechEae051Action.do?method=chechEae051',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

