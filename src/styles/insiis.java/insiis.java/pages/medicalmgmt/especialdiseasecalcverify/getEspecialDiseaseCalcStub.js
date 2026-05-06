//ODA Generated JavaScript Stub for EspecialDiseaseCalcVerifyVS.java.getEspecialDiseaseCalc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEspecialDiseaseCalcStub.js"></script>
function getEspecialDiseaseCalc(edcdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.edcdto = edcdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasecalcverify/GetEspecialDiseaseCalcAction.do?method=getEspecialDiseaseCalc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

