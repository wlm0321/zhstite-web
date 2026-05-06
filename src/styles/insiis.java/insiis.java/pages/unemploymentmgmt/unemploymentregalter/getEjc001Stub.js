//ODA Generated JavaScript Stub for UnemploymentRegAlterVS.java.getEjc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEjc001Stub.js"></script>
function getEjc001(ejc004,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc004 = ejc004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentregalter/GetEjc001Action.do?method=getEjc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

