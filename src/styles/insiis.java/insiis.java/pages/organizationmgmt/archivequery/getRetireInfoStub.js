//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getRetireInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRetireInfoStub.js"></script>
function getRetireInfo(aaz001,aae116,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae116 = aae116;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetRetireInfoAction.do?method=getRetireInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

