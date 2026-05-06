//ODA Generated JavaScript Stub for ReceiptDownVS.java.seleAe85
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleAe85Stub.js"></script>
function seleAe85(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/receipt/SeleAe85Action.do?method=seleAe85',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

