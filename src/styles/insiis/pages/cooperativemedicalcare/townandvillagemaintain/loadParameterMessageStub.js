//ODA Generated JavaScript Stub for CodeParameterVS.java.loadParameterMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadParameterMessageStub.js"></script>
function loadParameterMessage(aaa100,aaa102,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa100 = aaa100;
  ODA_TRANSMIT_OBJECT.aaa102 = aaa102;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/townandvillagemaintain/LoadParameterMessageAction.do?method=loadParameterMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

