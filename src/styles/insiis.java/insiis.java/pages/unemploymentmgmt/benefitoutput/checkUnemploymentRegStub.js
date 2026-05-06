//ODA Generated JavaScript Stub for BenefitOutputVS.java.checkUnemploymentReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkUnemploymentRegStub.js"></script>
function checkUnemploymentReg(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitoutput/CheckUnemploymentRegAction.do?method=checkUnemploymentReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

