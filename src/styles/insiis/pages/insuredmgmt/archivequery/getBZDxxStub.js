//ODA Generated JavaScript Stub for ArchiveQueryVS.java.getBZDxx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBZDxxStub.js"></script>
function getBZDxx(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivequery/GetBZDxxAction.do?method=getBZDxx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

