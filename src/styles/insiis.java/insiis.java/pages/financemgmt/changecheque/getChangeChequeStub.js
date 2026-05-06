//ODA Generated JavaScript Stub for ChangeChequeVS.java.getChangeCheque
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getChangeChequeStub.js"></script>
function getChangeCheque(eaz052,eaz055,eaz053,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz052 = eaz052;
  ODA_TRANSMIT_OBJECT.eaz055 = eaz055;
  ODA_TRANSMIT_OBJECT.eaz053 = eaz053;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/financemgmt/changecheque/GetChangeChequeAction.do?method=getChangeCheque',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

