//ODA Generated JavaScript Stub for ArchiveAlterVS.java.checkEab001IsExistOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkEab001IsExistOrNotStub.js"></script>
function checkEab001IsExistOrNot(eab001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab001 = eab001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/archivealter/CheckEab001IsExistOrNotAction.do?method=checkEab001IsExistOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

