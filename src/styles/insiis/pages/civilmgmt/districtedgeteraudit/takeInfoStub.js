//ODA Generated JavaScript Stub for DistrictEdgeTerAuditVS.java.takeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="takeInfoStub.js"></script>
function takeInfo(aac001,aaz002,aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmgmt/districtedgeteraudit/TakeInfoAction.do?method=takeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

