//ODA Generated JavaScript Stub for JBPaymentApprovedVS.java.PcheckAc43Aae140
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="PcheckAc43Aae140Stub.js"></script>
function PcheckAc43Aae140(aac001,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbpaymentapproved/PcheckAc43Aae140Action.do?method=PcheckAc43Aae140',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

