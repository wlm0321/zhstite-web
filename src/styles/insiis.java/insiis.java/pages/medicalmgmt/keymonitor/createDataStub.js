//ODA Generated JavaScript Stub for KeyMonitorVS.java.createData
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createDataStub.js"></script>
function createData(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/keymonitor/CreateDataAction.do?method=createData',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

