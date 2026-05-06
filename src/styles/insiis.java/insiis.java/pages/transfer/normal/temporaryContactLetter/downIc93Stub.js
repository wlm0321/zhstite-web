//ODA Generated JavaScript Stub for TemporaryContactLetterDownVS.java.downIc93
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downIc93Stub.js"></script>
function downIc93(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryContactLetter/DownIc93Action.do?method=downIc93',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

