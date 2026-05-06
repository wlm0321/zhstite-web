//ODA Generated JavaScript Stub for ProvisionalNoticeDwonVS.java.seleIC92
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleIC92Stub.js"></script>
function seleIC92(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/provisionalNotice/SeleIC92Action.do?method=seleIC92',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

