//ODA Generated JavaScript Stub for FeiShuiResultVS.java.getDuiZhangdowning
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDuiZhangdowningStub.js"></script>
function getDuiZhangdowning(aae002a,aae002b,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002a = aae002a;
  ODA_TRANSMIT_OBJECT.aae002b = aae002b;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/feishuijk/GetDuiZhangdowningAction.do?method=getDuiZhangdowning',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

