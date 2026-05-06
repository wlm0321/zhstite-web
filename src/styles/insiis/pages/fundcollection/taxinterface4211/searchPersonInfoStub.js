//ODA Generated JavaScript Stub for TaxInterface4211VS.java.searchPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchPersonInfoStub.js"></script>
function searchPersonInfo(dsqybm,aae030,aae031,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dsqybm = dsqybm;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.aae031 = aae031;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/taxinterface4211/SearchPersonInfoAction.do?method=searchPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

