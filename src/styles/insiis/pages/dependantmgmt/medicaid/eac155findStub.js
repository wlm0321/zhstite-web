//ODA Generated JavaScript Stub for MedicaidVS.java.eac155find
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="eac155findStub.js"></script>
function eac155find(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/medicaid/Eac155findAction.do?method=eac155find',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

