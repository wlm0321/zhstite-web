//ODA Generated JavaScript Stub for MedicaidVS.java.eac046find
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="eac046findStub.js"></script>
function eac046find(aac001,eac155,aae001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac155 = eac155;
  ODA_TRANSMIT_OBJECT.aae001 = aae001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/medicaid/Eac046findAction.do?method=eac046find',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

