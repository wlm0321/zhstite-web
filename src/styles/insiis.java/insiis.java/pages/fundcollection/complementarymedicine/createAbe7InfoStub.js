//ODA Generated JavaScript Stub for ComplementaryMedicineVS.java.createAbe7Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="createAbe7InfoStub.js"></script>
function createAbe7Info(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/complementarymedicine/CreateAbe7InfoAction.do?method=createAbe7Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

