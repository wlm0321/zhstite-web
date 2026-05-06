//ODA Generated JavaScript Stub for CivilMedClaimsAuditVS.java.takeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeInfoStub.js"></script>
function takeInfo(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmedical/civilmedclaimsaudit/TakeInfoAction.do?method=takeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

