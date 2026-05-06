//ODA Generated JavaScript Stub for EspecialDiseaseMgmtVS.java.queryInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryInfoStub.js"></script>
function queryInfo(edcDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcDTO = edcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasemgmt/QueryInfoAction.do?method=queryInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

