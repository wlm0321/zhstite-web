//ODA Generated JavaScript Stub for TemporaryReceiptDownVS.java.seleIC94
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleIC94Stub.js"></script>
function seleIC94(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryReceipt/SeleIC94Action.do?method=seleIC94',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

