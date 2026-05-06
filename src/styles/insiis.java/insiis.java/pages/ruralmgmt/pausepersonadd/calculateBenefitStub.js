//ODA Generated JavaScript Stub for PausePersonAddVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(aac001,aic162,eae007s,eae007jb,aac006,eic009,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aic162 = aic162;
  ODA_TRANSMIT_OBJECT.eae007s = eae007s;
  ODA_TRANSMIT_OBJECT.eae007jb = eae007jb;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  ODA_TRANSMIT_OBJECT.eic009 = eic009;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/pausepersonadd/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

