//ODA Generated JavaScript Stub for BenefitApplyRegVS.java.canApplyReg
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canApplyRegStub.js"></script>
function canApplyReg(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitapplyreg/CanApplyRegAction.do?method=canApplyReg',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

