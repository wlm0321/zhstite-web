//ODA Generated JavaScript Stub for UnemployPriceSubsidyPauseVS.java.searchStreet
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchStreetStub.js"></script>
function searchStreet(aae011,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae011 = aae011;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploypricesubsidypause/SearchStreetAction.do?method=searchStreet',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

