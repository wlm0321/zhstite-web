//ODA Generated JavaScript Stub for ReiExpVS.java.queryExpItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryExpItemStub.js"></script>
function queryExpItem(eiDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eiDTO = eiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/QueryExpItemAction.do?method=queryExpItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

