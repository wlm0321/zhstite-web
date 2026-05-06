//ODA Generated JavaScript Stub for UnemployPriceSubsidyPauseVS.java.retrivePerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrivePersonStub.js"></script>
function retrivePerson(aae002,eab009,eab030,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae002 = aae002;
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.eab030 = eab030;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploypricesubsidypause/RetrivePersonAction.do?method=retrivePerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

