//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getOrgFundInfoOfYear
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrgFundInfoOfYearStub.js"></script>
function getOrgFundInfoOfYear(aaz001,aae140,aae002start,aae002finish,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae002start = aae002start;
  ODA_TRANSMIT_OBJECT.aae002finish = aae002finish;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetOrgFundInfoOfYearAction.do?method=getOrgFundInfoOfYear',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

