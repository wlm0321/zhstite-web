//ODA Generated JavaScript Stub for SimpleInfoQueryVS.java.queryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoStub.js"></script>
function queryInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilcheckmgmt/simpleinfoquery/QueryInfoAction.do?method=queryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

