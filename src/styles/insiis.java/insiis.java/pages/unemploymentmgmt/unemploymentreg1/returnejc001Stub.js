//ODA Generated JavaScript Stub for UnemploymentReg1VS.java.returnejc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="returnejc001Stub.js"></script>
function returnejc001(ejc004,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc004 = ejc004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg1/Returnejc001Action.do?method=returnejc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

