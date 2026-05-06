//ODA Generated JavaScript Stub for AbnormalRecoverVS.java.getAbnormalInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAbnormalInfoStub.js"></script>
function getAbnormalInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/abnormalrecover/GetAbnormalInfoAction.do?method=getAbnormalInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

