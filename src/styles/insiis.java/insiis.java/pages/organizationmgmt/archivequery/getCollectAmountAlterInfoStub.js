//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getCollectAmountAlterInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectAmountAlterInfoStub.js"></script>
function getCollectAmountAlterInfo(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetCollectAmountAlterInfoAction.do?method=getCollectAmountAlterInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

