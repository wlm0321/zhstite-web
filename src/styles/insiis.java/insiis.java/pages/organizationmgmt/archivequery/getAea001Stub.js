//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getAea001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAea001Stub.js"></script>
function getAea001(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivequery/GetAea001Action.do?method=getAea001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

