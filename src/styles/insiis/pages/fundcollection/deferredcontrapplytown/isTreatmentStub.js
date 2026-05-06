//ODA Generated JavaScript Stub for DeferredContrApplyTownVS.java.isTreatment
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="isTreatmentStub.js"></script>
function isTreatment(aac001,eaz036,eaz037,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eaz036 = eaz036;
  ODA_TRANSMIT_OBJECT.eaz037 = eaz037;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/deferredcontrapplytown/IsTreatmentAction.do?method=isTreatment',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

