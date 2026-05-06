//ODA Generated JavaScript Stub for NetContinueAddAutoDDGSVS.java.getOrganizationInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrganizationInfoStub.js"></script>
function getOrganizationInfo(aaz001,cae005,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netcontinueaddverifyDDGS/GetOrganizationInfoAction.do?method=getOrganizationInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

