//ODA Generated JavaScript Stub for MeternitySubsidyVS.java.calcLastEjc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcLastEjc001Stub.js"></script>
function calcLastEjc001(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/maternitysubsidy/CalcLastEjc001Action.do?method=calcLastEjc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

