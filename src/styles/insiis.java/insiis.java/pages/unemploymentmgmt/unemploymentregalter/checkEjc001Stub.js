//ODA Generated JavaScript Stub for UnemploymentRegAlterVS.java.checkEjc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkEjc001Stub.js"></script>
function checkEjc001(ejc001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc001 = ejc001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentregalter/CheckEjc001Action.do?method=checkEjc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

