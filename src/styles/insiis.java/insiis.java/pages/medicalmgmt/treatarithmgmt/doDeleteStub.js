//ODA Generated JavaScript Stub for TreatArithMgmtVS.java.doDelete
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doDeleteStub.js"></script>
function doDelete(taDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.taDTO = taDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/treatarithmgmt/DoDeleteAction.do?method=doDelete',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

