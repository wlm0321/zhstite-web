//ODA Generated JavaScript Stub for BillReferVS.java.personUpdate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="personUpdateStub.js"></script>
function personUpdate(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/systembillmgmt/billrefer/PersonUpdateAction.do?method=personUpdate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

