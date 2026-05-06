//ODA Generated JavaScript Stub for UnemploymentReg1VS.java.checkIDIsNotExist
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkIDIsNotExistStub.js"></script>
function checkIDIsNotExist(ejc001,eje002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc001 = ejc001;
  ODA_TRANSMIT_OBJECT.eje002 = eje002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg1/CheckIDIsNotExistAction.do?method=checkIDIsNotExist',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

