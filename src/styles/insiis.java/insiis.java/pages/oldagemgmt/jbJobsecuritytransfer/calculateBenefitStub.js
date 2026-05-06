//ODA Generated JavaScript Stub for jbJobsecurityTransferVS.java.calculateBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitStub.js"></script>
function calculateBenefit(aac001,eac061,aac006,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  ODA_TRANSMIT_OBJECT.aac006 = aac006;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbJobsecuritytransfer/CalculateBenefitAction.do?method=calculateBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

