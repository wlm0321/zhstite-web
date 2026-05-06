//ODA Generated JavaScript Stub for ComInsAcceptVS.java.queryAcceptInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryAcceptInfoStub.js"></script>
function queryAcceptInfo(craDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.craDTO = craDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/commercialinsuranceaccept/QueryAcceptInfoAction.do?method=queryAcceptInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

