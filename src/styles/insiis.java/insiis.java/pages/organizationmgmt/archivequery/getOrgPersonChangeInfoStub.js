//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgPersonChangeInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgPersonChangeInfoStub.js"></script>
function getOrgPersonChangeInfo(aaz001,flag,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.flag = flag;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgPersonChangeInfoAction.do?method=getOrgPersonChangeInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

