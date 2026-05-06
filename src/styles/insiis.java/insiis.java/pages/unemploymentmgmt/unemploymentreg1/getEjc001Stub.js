//ODA Generated JavaScript Stub for UnemploymentReg1VS.java.getEjc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEjc001Stub.js"></script>
function getEjc001(ejc004,eje002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc004 = ejc004;
  ODA_TRANSMIT_OBJECT.eje002 = eje002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg1/GetEjc001Action.do?method=getEjc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

