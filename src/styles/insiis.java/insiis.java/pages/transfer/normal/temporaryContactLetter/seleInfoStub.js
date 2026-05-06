//ODA Generated JavaScript Stub for TemporaryContactLetterVS.java.seleInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="seleInfoStub.js"></script>
function seleInfo(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/transfer/temporaryContactLetter/SeleInfoAction.do?method=seleInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

