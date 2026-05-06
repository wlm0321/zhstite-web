//ODA Generated JavaScript Stub for TempTenantRegVS.java.checkEgressregReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkEgressregRegStub.js"></script>
function checkEgressregReg(chrDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.chrDTO = chrDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/temptenantreg/CheckEgressregRegAction.do?method=checkEgressregReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

