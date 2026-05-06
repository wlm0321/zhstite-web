//ODA Generated JavaScript Stub for InsureRegVS.java.getEa33Info
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEa33InfoStub.js"></script>
function getEa33Info(eab014,aab019,eab031,aab022,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eab014 = eab014;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.eab031 = eab031;
  ODA_TRANSMIT_OBJECT.aab022 = aab022;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/insurereg/GetEa33InfoAction.do?method=getEa33Info',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

