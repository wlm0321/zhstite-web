//ODA Generated JavaScript Stub for ArchiveAlterVS.java.getOrgAccInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgAccInfoStub.js"></script>
function getOrgAccInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetOrgAccInfoAction.do?method=getOrgAccInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

