//ODA Generated JavaScript Stub for BenefitConfirmVS.java.getEae003
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEae003Stub.js"></script>
function getEae003(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/GetEae003Action.do?method=getEae003',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

