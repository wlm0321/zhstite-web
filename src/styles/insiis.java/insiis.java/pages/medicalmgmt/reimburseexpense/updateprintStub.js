//ODA Generated JavaScript Stub for FeeForServicePrintVS.java.updateprint
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="updateprintStub.js"></script>
function updateprint(aDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aDTO = aDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/UpdateprintAction.do?method=updateprint',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

