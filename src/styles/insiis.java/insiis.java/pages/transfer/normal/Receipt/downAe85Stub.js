//ODA Generated JavaScript Stub for ReceiptDownVS.java.downAe85
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downAe85Stub.js"></script>
function downAe85(baowen,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.baowen = baowen;
  alert(baowen);
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/receipt/DownAe85Action.do?method=downAe85',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

