//ODA Generated JavaScript Stub for ImportItemProtectVS.java.queryCatalog
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryCatalogStub.js"></script>
function queryCatalog(cdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cdto = cdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/importitemprotect/QueryCatalogAction.do?method=queryCatalog',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

