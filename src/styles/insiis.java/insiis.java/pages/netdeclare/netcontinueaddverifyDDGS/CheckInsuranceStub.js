//ODA Generated JavaScript Stub for NetContinueAddAutoDDGSVS.java.CheckInsurance
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="CheckInsuranceStub.js"></script>
function CheckInsurance(cae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.cae001 = cae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netcontinueaddverifyDDGS/CheckInsuranceAction.do?method=CheckInsurance',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

