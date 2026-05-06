//ODA Generated JavaScript Stub for PayforespecialoutpacientVS.java.queryItemInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemInfoStub.js"></script>
function queryItemInfo(pqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pqDTO = pqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialoutpacient/QueryItemInfoAction.do?method=queryItemInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

