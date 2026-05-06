//ODA Generated JavaScript Stub for RetiredTwoTimeReimbursementVS.java.getGridInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getGridInfoStub.js"></script>
function getGridInfo(qemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.qemDTO = qemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/retiredtwotimereimbursement/GetGridInfoAction.do?method=getGridInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

