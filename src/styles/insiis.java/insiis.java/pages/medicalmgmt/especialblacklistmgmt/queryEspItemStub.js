//ODA Generated JavaScript Stub for EspecialBlackListMgmtVS.java.queryEspItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryEspItemStub.js"></script>
function queryEspItem(eblDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eblDTO = eblDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialblacklistmgmt/QueryEspItemAction.do?method=queryEspItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

