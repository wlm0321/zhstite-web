//ODA Generated JavaScript Stub for EspecialDiseaseRegVS.java.checkAka120
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAka120Stub.js"></script>
function checkAka120(aka120,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aka120 = aka120;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasereghos/CheckAka120Action.do?method=checkAka120',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

