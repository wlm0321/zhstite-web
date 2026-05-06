//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getHangAccountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getHangAccountInfoStub.js"></script>
function getHangAccountInfo(aaz001,aae140,aae030,aae031,aab051,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aae030 = aae030;
  ODA_TRANSMIT_OBJECT.aae031 = aae031;
  ODA_TRANSMIT_OBJECT.aab051 = aab051;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetHangAccountInfoAction.do?method=getHangAccountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

