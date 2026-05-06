//ODA Generated JavaScript Stub for ReiExpVS.java.doDisease
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doDiseaseStub.js"></script>
function doDisease(oiDTO,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.oiDTO = oiDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/DoDiseaseAction.do?method=doDisease',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

