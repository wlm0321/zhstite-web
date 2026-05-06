//ODA Generated JavaScript Stub for BatchLandtransToLandlessVS.java.corpInfoSearch
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="corpInfoSearchStub.js"></script>
function corpInfoSearch(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landtransmgmt/batchlandtranstolandless/CorpInfoSearchAction.do?method=corpInfoSearch',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

