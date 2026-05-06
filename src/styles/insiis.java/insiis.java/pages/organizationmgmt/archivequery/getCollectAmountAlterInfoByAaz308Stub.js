//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getCollectAmountAlterInfoByAaz308
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCollectAmountAlterInfoByAaz308Stub.js"></script>
function getCollectAmountAlterInfoByAaz308(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetCollectAmountAlterInfoByAaz308Action.do?method=getCollectAmountAlterInfoByAaz308',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

