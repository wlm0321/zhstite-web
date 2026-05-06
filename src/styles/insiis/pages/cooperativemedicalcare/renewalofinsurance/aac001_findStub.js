//ODA Generated JavaScript Stub for RenewalOfInsuranceVS.java.aac001_find
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="aac001_findStub.js"></script>
function aac001_find(eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/renewalofinsurance/Aac001_findAction.do?method=aac001_find',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

