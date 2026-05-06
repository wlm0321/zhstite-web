//ODA Generated JavaScript Stub for TaxInterface4211VS.java.getDsqybm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getDsqybmStub.js"></script>
function getDsqybm(id,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.id = id;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/taxinterface4211/GetDsqybmAction.do?method=getDsqybm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

