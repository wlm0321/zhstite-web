//ODA Generated JavaScript Stub for SpecialAccountVS.java.searchPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchPersonInfoStub.js"></script>
function searchPersonInfo(aac001,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/specialaccount/SearchPersonInfoAction.do?method=searchPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

