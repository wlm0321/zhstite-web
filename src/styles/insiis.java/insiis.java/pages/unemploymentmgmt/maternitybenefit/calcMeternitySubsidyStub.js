//ODA Generated JavaScript Stub for MeternitySubsidyVS.java.calcMeternitySubsidy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcMeternitySubsidyStub.js"></script>
function calcMeternitySubsidy(aac001,amc020,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/maternitysubsidy/CalcMeternitySubsidyAction.do?method=calcMeternitySubsidy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

