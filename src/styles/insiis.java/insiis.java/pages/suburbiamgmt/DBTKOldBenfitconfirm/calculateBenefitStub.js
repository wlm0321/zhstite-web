//ODA Generated JavaScript Stub for DBTKOldBenfitconfirmVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(aac001,eic009,eae007,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eic009 = eic009;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/dbtkoldbenfitconfirm/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

