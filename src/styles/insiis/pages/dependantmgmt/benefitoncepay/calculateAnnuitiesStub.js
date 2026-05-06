//ODA Generated JavaScript Stub for BenefitOncePayVS.java.calculateAnnuities
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateAnnuitiesStub.js"></script>
function calculateAnnuities(aac001,aae042,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitoncepay/CalculateAnnuitiesAction.do?method=calculateAnnuities',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

