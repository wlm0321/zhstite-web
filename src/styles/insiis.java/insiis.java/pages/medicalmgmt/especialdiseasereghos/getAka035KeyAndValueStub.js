//ODA Generated JavaScript Stub for EspecialDiseaseRegVS.java.getAka035KeyAndValue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
function getAka035KeyAndValue(oiDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.oiDTO = oiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasereghos/GetAka035KeyAndValueAction.do?method=getAka035KeyAndValue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

