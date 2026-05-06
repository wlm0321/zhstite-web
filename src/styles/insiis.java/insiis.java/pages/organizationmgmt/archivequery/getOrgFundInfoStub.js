//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgFundInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgFundInfoStub.js"></script>
function getOrgFundInfo(aaz001,aae140,aae002beg,aae002end,ead136,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae002beg = aae002beg;
  ODA_TRANSMIT_OBJECT.aae002end = aae002end;
  ODA_TRANSMIT_OBJECT.ead136 = ead136;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgFundInfoAction.do?method=getOrgFundInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

