//ODA Generated JavaScript Stub for AbnormalRecoverVS.java.getAbnormalInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAbnormalInsureStub.js"></script>
function getAbnormalInsure(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/abnormalrecover/GetAbnormalInsureAction.do?method=getAbnormalInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

