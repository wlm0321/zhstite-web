//ODA Generated JavaScript Stub for BenefitBatchPauseVS.java.retrivePerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrivePersonStub.js"></script>
function retrivePerson(aae002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitbatchpause/RetrivePersonAction.do?method=retrivePerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

