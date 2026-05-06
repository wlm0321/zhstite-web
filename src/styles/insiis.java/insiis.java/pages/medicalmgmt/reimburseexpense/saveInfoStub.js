//ODA Generated JavaScript Stub for ReiExpVS.java.saveInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveInfoStub.js"></script>
function saveInfo(riDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.riDTO = riDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SaveInfoAction.do?method=saveInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

