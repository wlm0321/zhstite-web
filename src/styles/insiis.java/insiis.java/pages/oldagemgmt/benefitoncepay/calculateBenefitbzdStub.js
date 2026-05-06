//ODA Generated JavaScript Stub for BenefitOncePayVS.java.calculateBenefitbzd
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefitbzdStub.js"></script>
function calculateBenefitbzd(benefitOncePayCalcDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.benefitOncePayCalcDTO = benefitOncePayCalcDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepay/CalculateBenefitbzdAction.do?method=calculateBenefitbzd',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

