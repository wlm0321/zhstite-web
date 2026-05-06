//ODA Generated JavaScript Stub for TemporaryContactLetterDownVS.java.seleIC93
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleIC93Stub.js"></script>
function seleIC93(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryContactLetter/SeleIC93Action.do?method=seleIC93',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

