//ODA Generated JavaScript Stub for BuildInjuryFundCalcVS.java.buildInjuryCalc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="buildInjuryCalcStub.js"></script>
function buildInjuryCalc(aaz289,aae019,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz289 = aaz289;
  ODA_TRANSMIT_OBJECT.aae019 = aae019;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/buildinjuryfundcalc/BuildInjuryCalcAction.do?method=buildInjuryCalc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

