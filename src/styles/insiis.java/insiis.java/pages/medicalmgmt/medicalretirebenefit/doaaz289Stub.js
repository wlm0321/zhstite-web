//ODA Generated JavaScript Stub for MedicalRetirebenefitVS.java.doaaz289
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doaaz289Stub.js"></script>
function doaaz289(sdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.sdto = sdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medicalretirebenefit/Doaaz289Action.do?method=doaaz289',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

