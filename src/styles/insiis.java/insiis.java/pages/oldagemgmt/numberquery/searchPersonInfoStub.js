//ODA Generated JavaScript Stub for NumOfPersonQueryVS.java.searchPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchPersonInfoStub.js"></script>
function searchPersonInfo(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/numberquery/SearchPersonInfoAction.do?method=searchPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

