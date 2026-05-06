//ODA Generated JavaScript Stub for TemporaryReceiptDownVS.java.downIC94
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downIC94Stub.js"></script>
function downIC94(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryReceipt/DownIC94Action.do?method=downIC94',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

