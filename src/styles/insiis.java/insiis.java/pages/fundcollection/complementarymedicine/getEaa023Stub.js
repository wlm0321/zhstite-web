//ODA Generated JavaScript Stub for ComplementaryMedicineVS.java.getEaa023
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEaa023Stub.js"></script>
function getEaa023(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/complementarymedicine/GetEaa023Action.do?method=getEaa023',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

