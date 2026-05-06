//ODA Generated JavaScript Stub for TempTenantRegVS.java.getEgressregInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEgressregInfoStub.js"></script>
function getEgressregInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/temptenantreg/GetEgressregInfoAction.do?method=getEgressregInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

