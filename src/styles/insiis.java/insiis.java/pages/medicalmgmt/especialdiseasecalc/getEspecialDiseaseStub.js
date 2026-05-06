//ODA Generated JavaScript Stub for EspecialDiseaseCalcVS.java.getEspecialDisease
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEspecialDiseaseStub.js"></script>
function getEspecialDisease(edcdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcdto = edcdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasecalc/GetEspecialDiseaseAction.do?method=getEspecialDisease',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

