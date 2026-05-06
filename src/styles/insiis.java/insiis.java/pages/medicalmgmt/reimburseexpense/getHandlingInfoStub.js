//ODA Generated JavaScript Stub for ReiExpVS.java.getHandlingInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHandlingInfoStub.js"></script>
function getHandlingInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/GetHandlingInfoAction.do?method=getHandlingInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

