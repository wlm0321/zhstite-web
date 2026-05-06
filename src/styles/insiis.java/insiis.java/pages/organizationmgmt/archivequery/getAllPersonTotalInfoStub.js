//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getAllPersonTotalInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAllPersonTotalInfoStub.js"></script>
function getAllPersonTotalInfo(tablename,aae140,aaz001,ezd001,aac031,eac070,aac008,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.tablename = tablename;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.ezd001 = ezd001;
  ODA_TRANSMIT_OBJECT.aac031 = aac031;
  ODA_TRANSMIT_OBJECT.eac070 = eac070;
  ODA_TRANSMIT_OBJECT.aac008 = aac008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetAllPersonTotalInfoAction.do?method=getAllPersonTotalInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

