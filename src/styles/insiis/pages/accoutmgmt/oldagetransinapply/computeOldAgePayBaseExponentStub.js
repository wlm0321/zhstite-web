//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.computeOldAgePayBaseExponent
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="computeOldAgePayBaseExponentStub.js"></script>
function computeOldAgePayBaseExponent(aae180,eae026,eac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae180 = aae180;
  ODA_TRANSMIT_OBJECT.eae026 = eae026;
  ODA_TRANSMIT_OBJECT.eac003 = eac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/ComputeOldAgePayBaseExponentAction.do?method=computeOldAgePayBaseExponent',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

