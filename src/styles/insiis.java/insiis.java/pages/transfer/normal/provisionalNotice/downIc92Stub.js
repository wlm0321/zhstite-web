//ODA Generated JavaScript Stub for ProvisionalNoticeDwonVS.java.downIc92
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="downIc92Stub.js"></script>
function downIc92(str,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.str = str;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/provisionalNotice/DownIc92Action.do?method=downIc92',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

