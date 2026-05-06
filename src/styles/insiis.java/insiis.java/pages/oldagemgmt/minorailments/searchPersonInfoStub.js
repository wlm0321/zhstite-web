//ODA Generated JavaScript Stub for MinorAilmentsVS.java.searchPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchPersonInfoStub.js"></script>
function searchPersonInfo(aaa111,param1,aaa036,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa111 = aaa111;
  ODA_TRANSMIT_OBJECT.param1 = param1;
  ODA_TRANSMIT_OBJECT.aaa036 = aaa036;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/minorailments/SearchPersonInfoAction.do?method=searchPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

