//ODA Generated JavaScript Stub for Before200008MedVS.java.calculate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateStub.js"></script>
function calculate(aaa121,aae041,aae042,aae180,aaz157,aaz159,aae140,aab033,eac003,eaa035,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  ODA_TRANSMIT_OBJECT.aae041 = aae041;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  ODA_TRANSMIT_OBJECT.aae180 = aae180;
  ODA_TRANSMIT_OBJECT.aaz157 = aaz157;
  ODA_TRANSMIT_OBJECT.aaz159 = aaz159;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  ODA_TRANSMIT_OBJECT.aab033 = aab033;
  ODA_TRANSMIT_OBJECT.eac003 = eac003;
  ODA_TRANSMIT_OBJECT.eaa035 = eaa035;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/before200008med/CalculateAction.do?method=calculate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

