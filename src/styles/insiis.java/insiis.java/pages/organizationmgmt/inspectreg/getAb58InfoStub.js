//ODA Generated JavaScript Stub for InspectRegVS.java.getAb58Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAb58InfoStub.js"></script>
function getAb58Info(aaz001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/inspectreg/GetAb58InfoAction.do?method=getAb58Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

