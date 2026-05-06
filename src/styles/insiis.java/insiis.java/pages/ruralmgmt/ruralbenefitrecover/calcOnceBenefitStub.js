//ODA Generated JavaScript Stub for RuralBenefitRecoverVS.java.calcOnceBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcOnceBenefitStub.js"></script>
function calcOnceBenefit(aac001,eae003,eac061,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/ruralbenefitrecover/CalcOnceBenefitAction.do?method=calcOnceBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

