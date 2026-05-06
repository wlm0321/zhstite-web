//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgFundAb10Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgFundAb10InfoStub.js"></script>
function getOrgFundAb10Info(aaz001,aae140,aae002start,aae002finish,aae078,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae002start = aae002start;
  ODA_TRANSMIT_OBJECT.aae002finish = aae002finish;
  ODA_TRANSMIT_OBJECT.aae078 = aae078;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgFundAb10InfoAction.do?method=getOrgFundAb10Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

