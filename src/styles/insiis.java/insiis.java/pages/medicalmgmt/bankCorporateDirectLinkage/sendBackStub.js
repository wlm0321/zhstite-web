//ODA Generated JavaScript Stub for TransferAccountsVS.java.sendBack
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="sendBackStub.js"></script>
function sendBack(orderNoStr,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.orderNoStr = orderNoStr;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/SendBackAction.do?method=sendBack',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

