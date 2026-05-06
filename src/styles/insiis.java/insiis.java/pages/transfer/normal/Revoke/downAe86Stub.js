//ODA Generated JavaScript Stub for RevokeDownVS.java.downAe86
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downAe86Stub.js"></script>
function downAe86(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/revoke/DownAe86Action.do?method=downAe86',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

