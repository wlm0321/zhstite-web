//ODA Generated JavaScript Stub for NegotiationsDrugsItemMgmt2VS.java.query
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryStub.js"></script>
function query(oiDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.oiDTO = oiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/negotiationsdrugsitemmgmt2/QueryAction.do?method=query',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

