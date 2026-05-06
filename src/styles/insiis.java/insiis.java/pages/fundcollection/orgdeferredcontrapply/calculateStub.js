//ODA Generated JavaScript Stub for OrgDeferredContrApplyVS.java.calculate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateStub.js"></script>
function calculate(grid,aaa121,eaa035,aab033,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid = grid;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.eaa035 = eaa035;
  ODA_TRANSMIT_OBJECT.aab033 = aab033;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/orgdeferredcontrapply/CalculateAction.do?method=calculate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

