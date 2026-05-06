//ODA Generated JavaScript Stub for OldTransoutInfoExportVS.java.createTransferData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createTransferDataStub.js"></script>
function createTransferData(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldtransoutinfoexport/CreateTransferDataAction.do?method=createTransferData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

