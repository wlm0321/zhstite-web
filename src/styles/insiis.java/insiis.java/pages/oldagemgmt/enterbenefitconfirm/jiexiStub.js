//ODA Generated JavaScript Stub for EnterbenefitConfirmVS.java.jiexi
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="jiexiStub.js"></script>
function jiexi(aaz159,eac004,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.eac004 = eac004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitconfirm/JiexiAction.do?method=jiexi',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

