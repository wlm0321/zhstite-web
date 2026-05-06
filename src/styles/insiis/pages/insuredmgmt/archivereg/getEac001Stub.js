//ODA Generated JavaScript Stub for ArchiveRegVS.java.getEac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEac001Stub.js"></script>
function getEac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/archivereg/GetEac001Action.do?method=getEac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

