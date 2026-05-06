//ODA Generated JavaScript Stub for InformationTableDown.java.receipt
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="receiptStub.js"></script>
function receipt(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/Information/ReceiptAction.do?method=receipt',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

