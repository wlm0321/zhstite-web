//ODA Generated JavaScript Stub for ReceiptVS.java.seleReceipt
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleReceiptStub.js"></script>
function seleReceipt(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/receipt/SeleReceiptAction.do?method=seleReceipt',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

