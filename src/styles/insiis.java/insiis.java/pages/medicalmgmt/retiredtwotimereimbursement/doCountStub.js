//ODA Generated JavaScript Stub for RetiredTwoTimeReimbursementVS.java.doCount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doCountStub.js"></script>
function doCount(mrriDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mrriDTO = mrriDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/retiredtwotimereimbursement/DoCountAction.do?method=doCount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

