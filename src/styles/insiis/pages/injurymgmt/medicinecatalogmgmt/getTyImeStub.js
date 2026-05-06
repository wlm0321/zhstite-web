//ODA Generated JavaScript Stub for MedicinecatalogmgmtVS.java.getTyIme
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getTyImeStub.js"></script>
function getTyIme(aka061,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aka061 = aka061;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medicinecatalogmgmt/GetTyImeAction.do?method=getTyIme',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

