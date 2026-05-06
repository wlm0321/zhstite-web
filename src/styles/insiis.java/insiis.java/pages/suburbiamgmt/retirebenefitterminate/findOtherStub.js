//ODA Generated JavaScript Stub for RetireBenefitTerminateVS.java.findOther
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findOtherStub.js"></script>
function findOther(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/retirebenefitterminate/FindOtherAction.do?method=findOther',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

