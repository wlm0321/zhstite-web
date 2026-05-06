//ODA Generated JavaScript Stub for PaymentItemMgmtVS.java.getIme
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getImeStub.js"></script>
function getIme(aka110,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aka110 = aka110;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/paymentitemmgmt/GetImeAction.do?method=getIme',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

