//ODA Generated JavaScript Stub for TemporaryContactLetterDownVS.java.revoke
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="revokeStub.js"></script>
function revoke(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryContactLetter/RevokeAction.do?method=revoke',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

