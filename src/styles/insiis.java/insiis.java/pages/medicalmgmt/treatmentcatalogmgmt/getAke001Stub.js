//ODA Generated JavaScript Stub for TreatmentCatalogVS.java.getAke001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAke001Stub.js"></script>
function getAke001(medDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.medDTO = medDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/treatmentcatalogmgmt/GetAke001Action.do?method=getAke001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

