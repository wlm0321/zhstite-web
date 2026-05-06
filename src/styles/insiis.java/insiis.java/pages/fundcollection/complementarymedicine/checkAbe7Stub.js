//ODA Generated JavaScript Stub for ComplementaryMedicineVS.java.checkAbe7
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAbe7Stub.js"></script>
function checkAbe7(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/complementarymedicine/CheckAbe7Action.do?method=checkAbe7',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

