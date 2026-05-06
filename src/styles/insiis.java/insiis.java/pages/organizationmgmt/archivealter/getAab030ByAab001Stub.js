//ODA Generated JavaScript Stub for ArchiveAlterVS.java.getAab030ByAab001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAab030ByAab001Stub.js"></script>
function getAab030ByAab001(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/GetAab030ByAab001Action.do?method=getAab030ByAab001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

