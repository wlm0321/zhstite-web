//ODA Generated JavaScript Stub for MedicinecatalogmgmtVS.java.getIme
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getImeStub.js"></script>
function getIme(ake002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ake002 = ake002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medicinecatalogmgmt/GetImeAction.do?method=getIme',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

