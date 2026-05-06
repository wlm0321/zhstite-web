//ODA Generated JavaScript Stub for MedicinecatalogmgmtVS.java.getRepeat
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRepeatStub.js"></script>
function getRepeat(emdDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.emdDTO = emdDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medicinecatalogmgmt/GetRepeatAction.do?method=getRepeat',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

