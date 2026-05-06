//ODA Generated JavaScript Stub for RenewalOfInsuranceVS.java.opinionHZYL
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="opinionHZYLStub.js"></script>
function opinionHZYL(aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/renewalofinsurance/OpinionHZYLAction.do?method=opinionHZYL',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

