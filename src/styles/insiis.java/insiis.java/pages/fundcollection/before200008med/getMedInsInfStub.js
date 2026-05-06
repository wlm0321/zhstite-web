//ODA Generated JavaScript Stub for Before200008MedVS.java.getMedInsInf
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMedInsInfStub.js"></script>
function getMedInsInf(aac001,aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/before200008med/GetMedInsInfAction.do?method=getMedInsInf',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

