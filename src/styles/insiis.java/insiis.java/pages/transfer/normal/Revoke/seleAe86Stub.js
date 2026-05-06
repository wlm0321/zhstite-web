//ODA Generated JavaScript Stub for RevokeDownVS.java.seleAe86
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleAe86Stub.js"></script>
function seleAe86(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/revoke/SeleAe86Action.do?method=seleAe86',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

