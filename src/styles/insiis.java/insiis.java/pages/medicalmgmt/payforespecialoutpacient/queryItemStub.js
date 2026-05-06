//ODA Generated JavaScript Stub for PayforespecialoutpacientVS.java.queryItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemStub.js"></script>
function queryItem(pqDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pqDTO = pqDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforespecialoutpacient/QueryItemAction.do?method=queryItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

