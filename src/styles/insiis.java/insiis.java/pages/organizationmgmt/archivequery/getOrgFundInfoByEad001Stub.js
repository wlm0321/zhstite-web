//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgFundInfoByEad001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgFundInfoByEad001Stub.js"></script>
function getOrgFundInfoByEad001(ead001,aaa121,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ead001 = ead001;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgFundInfoByEad001Action.do?method=getOrgFundInfoByEad001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

