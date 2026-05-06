//ODA Generated JavaScript Stub for MeternitySubsidyVS.java.canEnjoy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canEnjoyStub.js"></script>
function canEnjoy(aac001,amc020,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.amc020 = amc020;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/maternitysubsidy/CanEnjoyAction.do?method=canEnjoy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

