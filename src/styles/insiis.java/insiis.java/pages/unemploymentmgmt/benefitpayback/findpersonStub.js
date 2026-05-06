//ODA Generated JavaScript Stub for BenefitPayBackVS.java.findperson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findpersonStub.js"></script>
function findperson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitpayback/FindpersonAction.do?method=findperson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

