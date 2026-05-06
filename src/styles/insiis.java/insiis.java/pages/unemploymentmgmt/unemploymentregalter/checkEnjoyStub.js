//ODA Generated JavaScript Stub for UnemploymentRegAlterVS.java.checkEnjoy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkEnjoyStub.js"></script>
function checkEnjoy(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentregalter/CheckEnjoyAction.do?method=checkEnjoy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

