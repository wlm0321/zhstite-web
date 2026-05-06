//ODA Generated JavaScript Stub for MedicinecatalogmgmtVS.java.getAke001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAke001Stub.js"></script>
function getAke001(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medicinecatalogmgmt/GetAke001Action.do?method=getAke001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

