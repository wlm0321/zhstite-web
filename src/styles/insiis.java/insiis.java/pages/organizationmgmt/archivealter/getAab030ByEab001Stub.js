//ODA Generated JavaScript Stub for ArchiveAlterVS.java.getAab030ByEab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab030ByEab001Stub.js"></script>
function getAab030ByEab001(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetAab030ByEab001Action.do?method=getAab030ByEab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

