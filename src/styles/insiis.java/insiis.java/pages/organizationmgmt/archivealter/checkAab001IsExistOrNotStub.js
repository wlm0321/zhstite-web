//ODA Generated JavaScript Stub for ArchiveAlterVS.java.checkAab001IsExistOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAab001IsExistOrNotStub.js"></script>
function checkAab001IsExistOrNot(aab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/CheckAab001IsExistOrNotAction.do?method=checkAab001IsExistOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

