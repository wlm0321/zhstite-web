//ODA Generated JavaScript Stub for JBPayTheApplicationVS.java.computebt
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computebtStub.js"></script>
function computebt(eaz036,eaz037,aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaz036 = eaz036;
  ODA_TRANSMIT_OBJECT.eaz037 = eaz037;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/jbpaytheapplication/ComputebtAction.do?method=computebt',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

