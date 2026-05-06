//ODA Generated JavaScript Stub for personQueryInfoVS.java.getQueryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getQueryInfoStub.js"></script>
function getQueryInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/personquery/GetQueryInfoAction.do?method=getQueryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

