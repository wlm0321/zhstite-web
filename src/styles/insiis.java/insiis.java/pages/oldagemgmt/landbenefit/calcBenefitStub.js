//ODA Generated JavaScript Stub for LandbenefitVS.java.calcBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcBenefitStub.js"></script>
function calcBenefit(aac001,eae007,eic009,eie001,eic022,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  ODA_TRANSMIT_OBJECT.eic009 = eic009;
  ODA_TRANSMIT_OBJECT.eie001 = eie001;
  ODA_TRANSMIT_OBJECT.eic022 = eic022;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/landbenefit/CalcBenefitAction.do?method=calcBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

