//ODA Generated JavaScript Stub for UnemploymentPriceSubsidyVS.java.retrivePerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrivePersonStub.js"></script>
function retrivePerson(eab009,eab030,zzz999,eae008,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab009 = eab009;
  ODA_TRANSMIT_OBJECT.eab030 = eab030;
  ODA_TRANSMIT_OBJECT.zzz999 = zzz999;
  ODA_TRANSMIT_OBJECT.eae008 = eae008;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/unemploymentpricesubsidy/RetrivePersonAction.do?method=retrivePerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

