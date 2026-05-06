//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoStub.js"></script>
function getPersonInfo(tablename,aae140,aaz001,ezd001,aac031,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.tablename = tablename;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.ezd001 = ezd001;
  ODA_TRANSMIT_OBJECT.aac031 = aac031;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetPersonInfoAction.do?method=getPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

